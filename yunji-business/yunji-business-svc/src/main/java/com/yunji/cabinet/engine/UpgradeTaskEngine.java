package com.yunji.cabinet.engine;

import com.google.common.collect.Lists;
import com.yunji.cabinet.business.HardwareInteract;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.domain.UpgradeFileDO;
import com.yunji.cabinet.domain.UpgradeInfoDO;
import com.yunji.cabinet.domain.UpgradeTaskDO;
import com.yunji.cabinet.enums.UpgradeTaskStatus;
import com.yunji.cabinet.service.IUpgradeFileService;
import com.yunji.cabinet.service.IUpgradeInfoService;
import com.yunji.cabinet.service.IUpgradeTaskService;
import com.yunji.common.cache.LockUtil;
import com.yunji.common.constant.CabinetCode;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.common.ErrorEnum;
import com.yunji.common.model.params.CabinetUpgrade;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static com.yunji.common.constant.LockCacheConstant.CABINET_UPGRADE_LOCK;
import static com.yunji.system.context.SystemUtil.redisCache;

@Component
@Slf4j
public class UpgradeTaskEngine {

    @Resource
    private IUpgradeInfoService upgradeInfoService;

    @Resource
    private IUpgradeTaskService upgradeTaskService;

    @Resource
    private IUpgradeFileService upgradeFileService;

    @Resource
    HardwareInteract interact;

    @Async
    public void createTask(UpgradeTaskDO upgradeTaskDO, List<CabinetDO> list) {
        log.info("======================创建升级任务=======================");
        Long fileId = upgradeTaskDO.getFileId();
        UpgradeFileDO fileDO = upgradeFileService.select(fileId);
        Assert.isTrue(BeanUtils.isNotNull(fileDO), ErrorEnum.BUSINESS_712005.getText());
        List<UpgradeInfoDO> infoList = new ArrayList<>();
        for (CabinetDO cabinetDO : list) {
                UpgradeInfoDO infoDO = new UpgradeInfoDO();
                // 使用货柜原本的芯片类型和版本号
                BeanUtils.clone(cabinetDO, infoDO);
                infoDO.setTaskCode(upgradeTaskDO.getTaskCode());
                infoDO.setFileId(upgradeTaskDO.getFileId());
                infoDO.setSiteId(cabinetDO.getManagerId());
                infoDO.setSiteName(cabinetDO.getManagerName());
                if (fileDO.getFileCode().equals(cabinetDO.getVersion())) {
                    infoDO.setInfoStatus(UpgradeTaskStatus.BE_CANCEL.getCode());
                }else {
                    infoDO.setInfoStatus(UpgradeTaskStatus.TO_BE_START.getCode());
                }
                infoDO.setChipType(fileDO.getChipType());
                infoDO.setInfoStatus(UpgradeTaskStatus.TO_BE_START.getCode());
                infoList.add(infoDO);
        }
        upgradeInfoService.saveBatch(infoList);
        // 一个就绪中 其他都是等待中
        String taskCode = upgradeTaskDO.getTaskCode();
        Assert.isTrue(upgradeTaskService.modifyStatus(taskCode, UpgradeTaskStatus.BE_READY.getCode()
                , Lists.newArrayList(UpgradeTaskStatus.TO_BE_START.getCode())), ErrorEnum.BUSINESS_712004.getText());

        saveCache(infoList);
        startTask(taskCode);
        proceedTask(infoList, fileDO, taskCode);
    }

    private void saveCache(List<UpgradeInfoDO> infoList) {
        for (UpgradeInfoDO infoDO : infoList) {
            if (!infoDO.getInfoStatus().equals(UpgradeTaskStatus.BE_CANCEL.getCode())) {
                String infoRedis = CabinetCode.CABINET_UPGRADE_TASK + infoDO.getChipImei() + ":";
                redisCache().setHash(infoRedis, "readyTime", TimeUtils.getNowDate().getTime());
                redisCache().setHash(infoRedis, "currentId", infoDO.getInfoId());
            }
        }
    }

    private void startTask(String taskCode){
        Assert.isTrue(upgradeTaskService.modifyStatus(taskCode, UpgradeTaskStatus.IN_PROGRESS.getCode()
                , Lists.newArrayList(UpgradeTaskStatus.BE_READY.getCode())), ErrorEnum.BUSINESS_712004.getText());
        upgradeTaskService.startTask(taskCode);
    }

    private void proceedTask(List<UpgradeInfoDO> infoList, UpgradeFileDO fileDO, String taskCode) {
        // 校验当前进行的taskId 是不是缓存中的taskId 不是就改为已取消
        for (UpgradeInfoDO infoDO : infoList) {
            boolean b = LockUtil.lockWithoutThread(CABINET_UPGRADE_LOCK + infoDO.getChipImei(), 40, 80, TimeUnit.SECONDS);
            if (b) {
                // 如果被取消 直接不执行
                if (upgradeInfoService.checkCancel(infoDO.getInfoId())) {handleReset(infoDO); continue;}
                Long currentId = redisCache().getHash(CabinetCode.CABINET_UPGRADE_TASK + infoDO.getChipImei() + ":","currentId");
                // 任务不是最新任务则不执行
                if (BeanUtils.isNull(currentId) || !currentId.equals(infoDO.getInfoId())) {
                    LockUtil.unlock(CABINET_UPGRADE_LOCK + infoDO.getChipImei());
                    // 进行中
                    Assert.isTrue(upgradeInfoService.modifyStatus(infoDO.getInfoId(), UpgradeTaskStatus.BE_CANCEL.getCode(), Lists.newArrayList(UpgradeTaskStatus.TO_BE_START.getCode())));
                    continue;
                }
                // 执行任务等待硬件解锁
                upgradeInfoService.startTask(infoDO.getInfoId());

                CabinetUpgrade upgrade = new CabinetUpgrade();
                upgrade.setVersion(fileDO.getVersion());
                upgrade.setFileId(fileDO.getFileId());
                upgrade.setChip(infoDO.getChipImei());
                upgrade.setInfoId(infoDO.getInfoId());
                // 如果不在线或者升级失败 则进入定时任务等待执行 无需删除缓存 定时任务再去校验是否最新 需要执行定时任务
                if (!interact.upgrade(upgrade)) {
                    handleReset(infoDO);
                }
            }
        }
//        // 如果没有等待中的任务详情 说明整个任务都已结束
//        if (!upgradeInfoService.checkWaitInfo(taskCode)) {
//            Assert.isTrue(upgradeTaskService.modifyStatus(taskCode, UpgradeTaskStatus.BE_FINISHED.getCode()
//                    , Lists.newArrayList(UpgradeTaskStatus.IN_PROGRESS.getCode())), ErrorEnum.BUSINESS_712004.getText());
//            upgradeTaskService.closeTask(taskCode);
//        }
    }

    private void handleReset(UpgradeInfoDO infoDO){
        Long infoId = infoDO.getInfoId();
        String chipImei = infoDO.getChipImei();
        Assert.isTrue(upgradeInfoService.modifyWhetherRetry(infoId, LogicCode.YES, Lists.newArrayList(LogicCode.NO)));
        Assert.isTrue(upgradeInfoService.modifyStatus(infoId, UpgradeTaskStatus.TO_BE_START.getCode(), Lists.newArrayList(UpgradeTaskStatus.IN_PROGRESS.getCode())));
        // 需要清除缓存并释放锁
        String upgradeKey = CabinetCode.CABINET_UPGRADE + chipImei;
        redisCache().delete(upgradeKey);
        LockUtil.unLockWithoutThread(CABINET_UPGRADE_LOCK + chipImei);
    }

    @Async
    public void retryTask(UpgradeTaskDO task,List<UpgradeInfoDO> infoList) {
        Long fileId = task.getFileId();
        UpgradeFileDO fileDO = upgradeFileService.select(fileId);
        Assert.isTrue(BeanUtils.isNotNull(fileDO), ErrorEnum.BUSINESS_712005.getText());
        proceedTask(infoList, fileDO, task.getTaskCode());
    }
}
