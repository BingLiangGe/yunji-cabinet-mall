package com.yunji.cabinet.business;

import com.google.common.collect.Lists;
import com.yunji.base.engine.generate.BaseDataCodeGenerate;
import com.yunji.cabinet.bo.SpecificUpgradeCabinetBO;
import com.yunji.cabinet.bo.UpgradeInfoListBO;
import com.yunji.cabinet.convert.CabinetVersionCalculate;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.domain.UpgradeFileDO;
import com.yunji.cabinet.domain.UpgradeTaskDO;
import com.yunji.cabinet.dto.UpgradeTaskDTO;
import com.yunji.cabinet.engine.UpgradeTaskEngine;
import com.yunji.cabinet.enums.UpgradeTaskStatus;
import com.yunji.cabinet.enums.UpgradeTaskTypeEnum;
import com.yunji.cabinet.params.UpgradeTaskParam;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.cabinet.service.IUpgradeFileService;
import com.yunji.cabinet.service.IUpgradeInfoService;
import com.yunji.cabinet.service.IUpgradeTaskService;
import com.yunji.cabinet.vo.UpgradeInfoVO;
import com.yunji.cabinet.vo.UpgradeTaskVO;
import com.yunji.common.base.Triple;
import com.yunji.common.cache.LockUtil;
import com.yunji.common.constant.CabinetCode;
import com.yunji.common.constant.PrefixConstant;
import com.yunji.common.utils.StringUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

import static com.yunji.common.constant.LockCacheConstant.CABINET_UPGRADE_LOCK;
import static com.yunji.system.context.SystemUtil.redisCache;

@Component
public class UpgradeTaskBusiness {

    @Resource
    private IUpgradeTaskService upgradeTaskService;

    @Resource
    private UpgradeTaskEngine upgradeTaskEngine;

    @Resource
    private IUpgradeInfoService upgradeInfoService;

    @Resource
    private IUpgradeFileService upgradeFileService;

    @Resource
    private ICabinetService cabinetService;

    private final String errorMessage = "{}货柜参数与文件不一致,机型-芯片类型-芯片版本,前者为:{}-{}-{},后者为:{}-{}-{}";

    //FIXME 新版本之后的校验
//    public void checkChipType(List<CabinetDO> list, UpgradeFileDO fileDO) {
//        String modelType = fileDO.getModelType();
//        String chipType = fileDO.getChipType();
//        String version = fileDO.getVersion();
//        String message;
//        for (CabinetDO cabinetDO : list) {
//            Triple<String, String, String> triple = CabinetVersionCalculate.getTaskCheckParam(cabinetDO.getVersion());
//            String cabinetModelType = triple.getFirst();
//            String cabinetChipType = triple.getSecond();
//            String cabinetVersion = triple.getThird();
//            if (!modelType.equals(cabinetModelType) || !chipType.equals(cabinetChipType) || !version.equals(cabinetVersion)) {
//                message = StringUtils.format(errorMessage, cabinetDO.getContainerName()
//                        , cabinetModelType, cabinetChipType, cabinetVersion, modelType, chipType, version);
//                throw new RuntimeException(message);
//            }
//        }
//    }


    // FIXME 老版本
    private void checkChipType(List<CabinetDO> list, UpgradeFileDO fileDO) {
        for (CabinetDO cabinetDO : list) {
            String version = cabinetDO.getVersion();
            if (version == null){
                throw new RuntimeException("未找到版本号");
            }
            String chipType = version.substring(0,2);
            if (!chipType.equals(fileDO.getChipType().substring(0,2))){
                throw new RuntimeException("版本不一致");
            }
        }
    }

    public Long create(UpgradeTaskDTO dto) {
        Integer taskType = dto.getTaskType();
        SpecificUpgradeCabinetBO bo = new SpecificUpgradeCabinetBO();
        BeanUtils.clone(dto, bo);
        if (BeanUtils.isNotNull(dto.getContainerIds())) {
            if (UpgradeTaskTypeEnum.BATCH.getCode().equals(taskType)) {
                bo.setIgnoreContainerIds(dto.getContainerIds());
            } else {
                bo.setExistContainerIds(dto.getContainerIds());
            }
        }
        List<CabinetDO> list = cabinetService.specificUpgradeCabinetList(bo);

        UpgradeFileDO fileDO = upgradeFileService.select(dto.getFileId());

        // 校验是否版本一致和有无版本
        // 没有货柜版本的 先去调硬件获取版本号
//        checkChipType(list,fileDO);

        // 获取所有满足条件的货柜chip码 放入升级
        UpgradeTaskDO upgradeTaskDO = new UpgradeTaskDO();
        BeanUtils.clone(dto, upgradeTaskDO);
        upgradeTaskDO.setStartTime(TimeUtils.getNowDate());
        upgradeTaskDO.setVersion(upgradeFileService.getVersion(dto.getFileId()));
        upgradeTaskDO.setTaskCode(BaseDataCodeGenerate.generateSiteAuditCode(PrefixConstant.CABINET_UPGRADE_TASK));
        upgradeTaskDO.setFacilityNums(list.size());
        upgradeTaskService.create(upgradeTaskDO);
        Long fileId = upgradeTaskDO.getFileId();
        upgradeTaskEngine.createTask(upgradeTaskDO, list);

        return fileId;
    }


    public List<UpgradeTaskVO> search(UpgradeTaskParam param) {
        return upgradeTaskService.searchVOList(param);
    }

    public UpgradeTaskVO select(String taskCode) {
        UpgradeTaskVO vo = upgradeTaskService.selectVO(taskCode);
        UpgradeInfoListBO bo = new UpgradeInfoListBO();
        bo.setTaskCode(taskCode);
        List<UpgradeInfoVO> voList = upgradeInfoService.searchVO(bo);
        vo.setInfoList(voList);
        vo.setWaitFacility(upgradeInfoService.countNumsByStatus(taskCode, UpgradeTaskStatus.TO_BE_START.getCode()));
        vo.setCancelFacility(upgradeInfoService.countNumsByStatus(taskCode, UpgradeTaskStatus.BE_CANCEL.getCode()));
        vo.setCompleteFacility(upgradeInfoService.countNumsByStatus(taskCode, UpgradeTaskStatus.BE_FINISHED.getCode()));
        return vo;
    }

    public boolean closeTask(String taskCode) {
        // 释放锁和缓存
        List<String> imeiList = upgradeInfoService.unFinishImeiList(taskCode);
        for (String chipImei : imeiList) {
            String upgradeKey = CabinetCode.CABINET_UPGRADE + chipImei;
            redisCache().delete(upgradeKey);
            LockUtil.unLockWithoutThread(CABINET_UPGRADE_LOCK + chipImei);
        }

        upgradeInfoService.closeTaskByTaskCode(taskCode);
        return upgradeTaskService.modifyStatus(taskCode, UpgradeTaskStatus.BE_CANCEL.getCode(), Lists.newArrayList(
                UpgradeTaskStatus.TO_BE_START.getCode(), UpgradeTaskStatus.BE_READY.getCode(), UpgradeTaskStatus.IN_PROGRESS.getCode()
        ));
    }
}