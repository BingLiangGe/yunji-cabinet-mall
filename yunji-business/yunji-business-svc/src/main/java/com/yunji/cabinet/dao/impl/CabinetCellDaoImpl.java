package com.yunji.cabinet.dao.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.yunji.base.domain.BelongDO;
import com.yunji.cabinet.bo.CabinetCellListQueryBO;
import com.yunji.cabinet.bo.CabinetCellSelectQueryBO;
import com.yunji.cabinet.bo.CabinetCellUpdateBO;
import com.yunji.cabinet.bo.FillCargoBO;
import com.yunji.cabinet.dao.ICabinetCellDao;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.mapper.CabinetCellMapper;
import com.yunji.cabinet.vo.CellProductCountVO;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.utils.ConvertDataUtil;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Repository
public class CabinetCellDaoImpl extends BaseDaoImpl<CabinetCellMapper, CabinetCell> implements ICabinetCellDao {

    @Override
    public boolean deleteByContainerIds(Long... ids) {
        return remove(new LambdaQueryWrapper<CabinetCell>()
                .in(CabinetCell::getContainerId, Arrays.asList(ids)));
    }

    @Override
    public List<CabinetCell> searchCountCell(CabinetCellListQueryBO bo) {
        MPJLambdaWrapper<CabinetCell> wrapper = new MPJLambdaWrapper<>();
        return selectJoinList(CabinetCell.class, wrapper.select(CabinetCell::getCellId)
                .select(CabinetCell::getContainerId)
                .select(CabinetCell::getProductId)
                .select(CabinetCell::getOrdinal)
                .select(CabinetCell::getStatus)
                .leftJoin(CabinetDO.class, CabinetDO::getContainerId, CabinetCell::getContainerId)
                .leftJoin(BelongDO.class, BelongDO::getBelongId, CabinetDO::getBelongId)
                .eq(BeanUtils.isNotNull(bo.getStatus()), CabinetCell::getStatus, bo.getStatus())
                .eq(BeanUtils.isNotNull(bo.getManagerId()), BelongDO::getSiteId, bo.getManagerId())
                .eq(BeanUtils.isNotNull(bo.getProductId()), CabinetCell::getProductId, bo.getProductId()));
    }

    @Override
    public boolean update(CabinetCellUpdateBO bo) {
        return update(new LambdaUpdateWrapper<CabinetCell>()
                .set(BeanUtils.isNotNull(bo.getProductId()), CabinetCell::getProductId, bo.getProductId())
                .set(BeanUtils.isNotNull(bo.getUnlock()), CabinetCell::getUnlock, bo.getUnlock())
                .set(BeanUtils.isNotNull(bo.getStatus()), CabinetCell::getStatus, bo.getStatus())
                .set(BeanUtils.isNotNull(bo.getStatus()), CabinetCell::getStatusUpdateTime, TimeUtils.getNowDate())
                .set(BeanUtils.isNotNull(bo.getSendStatus()), CabinetCell::getSendStatus, bo.getSendStatus())
                .eq(BeanUtils.isNotNull(bo.getCellId()), CabinetCell::getCellId, bo.getCellId())
                .eq(BeanUtils.isNotNull(bo.getOrdinal()), CabinetCell::getOrdinal, bo.getOrdinal())
                .eq(BeanUtils.isNotNull(bo.getContainerId()), CabinetCell::getContainerId, bo.getContainerId()));
    }

    @Override
    public int getRemainProduct(Long containerId) {
        return baseMapper.getRemainProduct(containerId);
    }

    @Override
    public CabinetCell select(CabinetCellSelectQueryBO bo) {
        return getOne(new LambdaQueryWrapper<CabinetCell>()
                .eq(BeanUtils.isNotNull(bo.getOrdinal()), CabinetCell::getOrdinal, bo.getOrdinal())
                .eq(BeanUtils.isNotNull(bo.getCabinetId()), CabinetCell::getContainerId, bo.getCabinetId()));
    }

    @Override
    public boolean addProduct(Long cabinetId, Integer... nums) {
        return update(new LambdaUpdateWrapper<CabinetCell>()
                .set(CabinetCell::getStatus, LogicCode.YES)
                .set(CabinetCell::getSendStatus, LogicCode.YES)
                .set(CabinetCell::getStatusUpdateTime, TimeUtils.getNowDate())
                .eq(CabinetCell::getContainerId, cabinetId)
                .in(CabinetCell::getOrdinal, Arrays.asList(nums)));
    }

    @Override
    public List<CellProductCountVO> countCellProduct(Long belongId) {
        return baseMapper.countCellProduct(belongId);
    }

    @Override
    public List<FillCargoBO> searchFillCargoCells(LocalDateTime localDateTime) {
        MPJLambdaWrapper<CabinetCell> wrapper = new MPJLambdaWrapper<>();
        return selectJoinList(FillCargoBO.class, wrapper.selectAll(CabinetCell.class)
                .leftJoin(CabinetDO.class, CabinetDO::getContainerId, CabinetCell::getContainerId)
                .eq(CabinetCell::getStatus, LogicCode.NO)
                .eq(CabinetCell::getSendStatus, LogicCode.NO)
                .le(CabinetCell::getStatusUpdateTime, localDateTime));
    }

    @Override
    public List<CabinetCell> searchByContainerId(Long containerId) {
        return list(new LambdaQueryWrapper<CabinetCell>()
                .eq(CabinetCell::getContainerId, containerId));
    }

    @Override
    public List<CabinetCell> search(CabinetCellListQueryBO bo) {
        return list(new LambdaQueryWrapper<CabinetCell>()
                .eq(BeanUtils.isNotNull(bo.getContainerId()), CabinetCell::getContainerId, bo.getContainerId())
                .in(BeanUtils.isNotNull(bo.getOrdinals()), CabinetCell::getOrdinal, ConvertDataUtil.array2List(bo.getOrdinals())));
    }

    @Override
    public List<String> searchProductIdsByContainerId(List<Long> containerIds) {
        return listObjs(new LambdaQueryWrapper<CabinetCell>()
                .select(CabinetCell::getProductId)
                .in(CabinetCell::getContainerId,containerIds),Object::toString
        );
    }

}
