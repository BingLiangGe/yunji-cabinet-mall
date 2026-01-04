package com.yunji.cabinet.dao.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.google.common.base.Optional;
import com.yunji.base.bo.ChangeBindBO;
import com.yunji.cabinet.bo.*;
import com.yunji.cabinet.dao.ICabinetDao;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.mapper.CabinetMapper;
import com.yunji.cabinet.params.SpecificUpgradeCabinetParam;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.common.utils.ConvertDataUtil;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.storage.dto.StorageFiledDTO;
import cn.hutool.core.lang.Pair;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.dao.impl
 * @Title: CabinetDaoImpl
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-24 13:59:09      V1.0        huaaotian       新建类
 */
@Repository
public class CabinetDaoImpl extends BaseDaoImpl<CabinetMapper, CabinetDO> implements ICabinetDao {

    @Resource
    CabinetMapper cabinetMapper;

//    @Override
//    public List<Map<String, Object>> countCabinet(String filed) {
//        QueryWrapper<Cabinet> wrapper = new QueryWrapper<>();
//        wrapper.select(filed + ", count(*) AS containerNums").groupBy(filed);
//        wrapper.lambda().eq(Cabinet::getDelFlag, LogicCode.NO);
//        return cabinetMapper.selectMaps(wrapper);
//    }

    @Override
    public Long getBelongIdByContainerId(Long containerId) {
        LambdaQueryWrapper<CabinetDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(CabinetDO::getBelongId).eq(CabinetDO::getContainerId, containerId);
        return getOne(wrapper).getBelongId();
    }

    @Override
    public List<CabinetDO> search(CabinetListQueryBO bo) {
        return list(new LambdaQueryWrapper<CabinetDO>()
                .eq(BeanUtils.isNotNull(bo.getAgentId()), CabinetDO::getAgentId, bo.getAgentId())
                .eq(BeanUtils.isNotNull(bo.getSiteId()), CabinetDO::getManagerId, bo.getSiteId())
                .isNull(!bo.isWhetherBind(), CabinetDO::getBelongId)
                .isNotNull(bo.isWhetherBind(), CabinetDO::getBelongId)
                .isNull(BeanUtils.isNotNull(bo.getVersionBind()),CabinetDO::getVersion)
                .like(BeanUtils.isNotNull(bo.getVersion()), CabinetDO::getVersion, bo.getVersion())
                .like(BeanUtils.isNotNull(bo.getSiteName()), CabinetDO::getManagerName, bo.getSiteName())
                .like(BeanUtils.isNotNull(bo.getAgentName()), CabinetDO::getAgentName, bo.getAgentName())
                .like(BeanUtils.isNotNull(bo.getContainerName()), CabinetDO::getContainerName, bo.getContainerName())
                .in(BeanUtils.isNotNull(bo.getTypeIds()), CabinetDO::getTypeId, bo.getTypeIds())
                .in(BeanUtils.isNotNull(bo.getOnlineStatusList()), CabinetDO::getOnlineStatus, bo.getOnlineStatusList())
                .in(BeanUtils.isNotNull(bo.getAgentIds()), CabinetDO::getAgentId, bo.getAgentIds())
                .in(BeanUtils.isNotNull(bo.getSiteIds()), CabinetDO::getManagerId, bo.getAgentIds())
                .in(BeanUtils.isNotNull(bo.getVersionList()), CabinetDO::getVersion, bo.getVersionList())
                .in(BeanUtils.isNotNull(bo.getContainerIds()), CabinetDO::getContainerId, bo.getContainerIds()));
    }

    @Override
    public CabinetDO select(CabinetSelectQueryBo bo) {
        return getOne(new LambdaQueryWrapper<CabinetDO>()
                .eq(BeanUtils.isNotNull(bo.getChipSn()), CabinetDO::getChipSn, bo.getChipSn())
                .eq(BeanUtils.isNotNull(bo.getChipImei()), CabinetDO::getChipImei, bo.getChipImei())
                .and(BeanUtils.isNotNull(bo.getQrcode()), w -> {
                    w.eq(CabinetDO::getQrcode, bo.getQrcode()).or().eq(CabinetDO::getChipImei, bo.getQrcode());
                }));
    }

    @Override
    public boolean changeAgent(ChangeBindBO bo) {
        return update(new LambdaUpdateWrapper<CabinetDO>()
                .set(CabinetDO::getBelongId, bo.getBelongId())
                .set(CabinetDO::getAgentId, bo.getAgentId())
                .set(CabinetDO::getAgentName, bo.getAgentName())
                .eq(CabinetDO::getManagerId, bo.getSiteId()));
    }

    @Override
    public boolean checkCabinet(CabinetCheckBO bo) {
        return lambdaQuery().eq(BeanUtils.isNotNull(bo.getContainerId()), CabinetDO::getContainerId, bo.getContainerId())
                .eq(BeanUtils.isNotNull(bo.getChipImei()), CabinetDO::getChipImei, bo.getChipImei())
                .in(BeanUtils.isNotNull(bo.getShapeIds()), CabinetDO::getShapeId, ConvertDataUtil.array2List(bo.getShapeIds())).exists();
    }

    @Override
    public boolean resetCabinetQrcode(Long cabinetId) {
        return baseMapper.resetCabinetQrcode(cabinetId) > 0;
    }

    @Override
    public int countCabinet(CabinetCountBO bo) {
        Long count = lambdaQuery().eq(BeanUtils.isNotNull(bo.getAgentId()), CabinetDO::getAgentId, bo.getAgentId()).count();
        return Optional.fromNullable(count).or(0L).intValue();
    }

    @Override
    public List<String> searchTableField(StorageFiledDTO param) {
        return baseMapper.searchTableField(param);
    }

    @Override
    public List<Long> searchContainerIdsBySiteId(Long siteId) {
        return listObjs(new LambdaQueryWrapper<CabinetDO>()
                .select(CabinetDO::getContainerId)
                .eq(CabinetDO::getManagerId, siteId));
    }

    @Override
    public CabinetDO getByQrcode(String qrCode) {
        return lambdaQuery().eq(CabinetDO::getQrcode, qrCode).one();
    }

    @Override
    public List<CabinetDO> specificUpgradeCabinetList(SpecificUpgradeCabinetBO bo) {
        List<String> chipTypeList = bo.getChipTypeList();
        return list(new LambdaQueryWrapper<CabinetDO>()
                .isNull(!bo.isWhetherBind(), CabinetDO::getBelongId)
                .isNotNull(bo.isWhetherBind(), CabinetDO::getBelongId)
                .like(BeanUtils.isNotNull(bo.getContainerName()), CabinetDO::getContainerName, bo.getContainerName())
                .in(BeanUtils.isNotNull(bo.getTypeIds()), CabinetDO::getTypeId, bo.getTypeIds())
                .in(BeanUtils.isNotNull(bo.getOnlineStatusList()), CabinetDO::getOnlineStatus, bo.getOnlineStatusList())
                .in(BeanUtils.isNotNull(bo.getAgentIds()), CabinetDO::getAgentId, bo.getAgentIds())
                .in(BeanUtils.isNotNull(bo.getSiteIds()), CabinetDO::getManagerId, bo.getAgentIds())
                .in(BeanUtils.isNotNull(bo.getVersionList()), CabinetDO::getVersion, bo.getVersionList())
                .in(BeanUtils.isNotNull(bo.getExistContainerIds()), CabinetDO::getContainerId, bo.getExistContainerIds())
                .and(!CollectionUtils.isEmpty(chipTypeList), w -> {
                    for (String chipType : chipTypeList) {
                        w.like(CabinetDO::getVersion,chipType).or();
                    }
                })
                .notIn(BeanUtils.isNotNull(bo.getIgnoreContainerIds()), CabinetDO::getContainerId, bo.getIgnoreContainerIds())
                .orderByDesc(CabinetDO::getCreateTime));
    }

    @Override
    public List<CabinetDO> specificUpgradeCabinetVOList(SpecificUpgradeCabinetParam bo) {
        List<String> chipTypeList = bo.getChipTypeList();
        return pageList(bo, new LambdaQueryWrapper<CabinetDO>()
                .isNull(!bo.isWhetherBind(), CabinetDO::getBelongId)
                .isNotNull(bo.isWhetherBind(), CabinetDO::getBelongId)
                .like(BeanUtils.isNotNull(bo.getContainerName()), CabinetDO::getContainerName, bo.getContainerName())
                .in(BeanUtils.isNotNull(bo.getTypeIds()), CabinetDO::getTypeId, bo.getTypeIds())
                .in(BeanUtils.isNotNull(bo.getOnlineStatusList()), CabinetDO::getOnlineStatus, bo.getOnlineStatusList())
                .in(BeanUtils.isNotNull(bo.getAgentIds()), CabinetDO::getAgentId, bo.getAgentIds())
                .in(BeanUtils.isNotNull(bo.getSiteIds()), CabinetDO::getManagerId, bo.getSiteIds())
                .in(BeanUtils.isNotNull(bo.getVersionList()), CabinetDO::getVersion, bo.getVersionList())
                .and(!CollectionUtils.isEmpty(chipTypeList), w -> {
                    for (String chipType : chipTypeList) {
                        w.like(CabinetDO::getVersion,"-"+chipType+"-").or();
                    }
                })
                .orderByDesc(CabinetDO::getCreateTime));
    }

    @Override
    public List<Long> getContainerIdsBySiteId(Long siteId) {
        return baseMapper.getContainerIdsBySiteId(siteId);
    }

    @Override
    public List<Pair<Long, Integer>> countOutStockContainer() {
        return baseMapper.countOutStockContainer();
    }

    @Override
    public boolean isRepeatName(String containerName,Long containerId) {
        return lambdaQuery().eq(CabinetDO::getContainerName,containerName).ne(CabinetDO::getContainerId,containerId).exists();
    }
}