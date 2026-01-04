package com.yunji.base.dao.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.google.common.base.Optional;
import com.yunji.base.bo.StaffNoticeQueryBO;
import com.yunji.base.bo.StaffNoticeSelectBO;
import com.yunji.base.dao.IStaffNoticeDao;
import com.yunji.base.dto.OperateReadDTO;
import com.yunji.base.mapper.IStaffNoticeMapper;
import com.yunji.base.params.MessageParam;
import com.yunji.base.vo.StaffNoticeVO;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.common.model.domain.SiteDO;
import com.yunji.common.model.domain.StaffNoticeDO;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.user.dao.impl
 * @Title: StaffNoticeDaoImpl
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-31 10:59:08      V1.0        huaaotian       新建类
 */
@Repository
public class StaffNoticeDaoImpl extends BaseDaoImpl<IStaffNoticeMapper, StaffNoticeDO> implements IStaffNoticeDao {

    @Override
    public boolean updateReadStatus(OperateReadDTO dto) {
        LambdaUpdateWrapper<StaffNoticeDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(StaffNoticeDO::getReadStatus, dto.getReadStatus())
                .eq(BeanUtils.isNotNull(dto.getMessageType()), StaffNoticeDO::getMessageType, dto.getMessageType())
                .eq(BeanUtils.isNotNull(dto.getNoticeId()), StaffNoticeDO::getNoticeId, dto.getNoticeId());
        return update(updateWrapper);
    }

//    @Override
//    public Integer totalFillCargoNums(Long staffId) {
//        return this.baseMapper.totalFillCargoNums(staffId);
//    }
//
//    @Override
//    public Integer monthFillCargoNums(String month, Long staffId) {
//        return this.baseMapper.monthFillCargoNums(staffId, month);
//    }
//
//    @Override
//    public Integer todayFillCargoNums(Long staffId) {
//        return this.baseMapper.todayFillCargoNums(staffId);
//    }
//
//    @Override
//    public List<FillCargoTimeDataVO> yearFillCargoNums(Long id) {
//        return this.baseMapper.yearFillCargoNums(id);
//    }

    @Override
    public void allRead(MessageParam param) {
        lambdaUpdate().eq(param.getStaffId() != null, StaffNoticeDO::getStaffId, param.getStaffId())
                .eq(param.getAgentId() != null, StaffNoticeDO::getAgentId, param.getAgentId())
                .eq(param.getManagerId() != null, StaffNoticeDO::getManagerId, param.getManagerId())
                .eq(param.getUserType() != null, StaffNoticeDO::getUserType, param.getUserType())
                .ne(StaffNoticeDO::getMessageType, 4)
                .set(StaffNoticeDO::getReadStatus, 1).update();
    }


    @Override
    public List<StaffNoticeVO> listJoinStaffNotice(MessageParam param) {
        MPJLambdaWrapper<StaffNoticeDO> wrapper = new MPJLambdaWrapper<>();
        MPJLambdaWrapper<StaffNoticeDO> mpj = wrapper.select(StaffNoticeDO::getMessageType).selectAll(SysNoticeDO.class)
                .selectAs(SiteDO::getId, "siteId").select(SiteDO::getSiteName)
                .innerJoin(SysNoticeDO.class, SysNoticeDO::getNoticeId, StaffNoticeDO::getNoticeId)
                .leftJoin(SiteDO.class, SiteDO::getId, StaffNoticeDO::getSiteId)
                .in(param.getIds() != null, StaffNoticeDO::getNoticeId, param.getIds())
                .eq(param.getStaffId() != null, StaffNoticeDO::getStaffId, param.getStaffId())
                .eq(param.getAgentId() != null, StaffNoticeDO::getAgentId, param.getAgentId())
                .eq(param.getManagerId() != null, StaffNoticeDO::getManagerId, param.getManagerId())
                .eq(param.getUserType() != null, StaffNoticeDO::getUserType, param.getUserType())
                .eq(param.getNoticeType() != null, SysNoticeDO::getNoticeType, param.getNoticeType())
                .orderByDesc(StaffNoticeDO::getCreateTime);
        return selectJoinList(StaffNoticeVO.class, mpj);
    }

    @Override
    public List<StaffNoticeDO> search(StaffNoticeQueryBO build) {
        return lambdaQuery()
                .eq(build.getMessageType() != null, StaffNoticeDO::getMessageType, build.getMessageType())
                .eq(build.getUserType() != null, StaffNoticeDO::getMessageType, build.getUserType())
                .eq(build.getNoticeId() != null, StaffNoticeDO::getNoticeId, build.getNoticeId())
                .list();
    }

    @Override
    public Integer sumUnread(MessageParam param) {
        Long count = lambdaQuery()
                .eq(StaffNoticeDO::getReadStatus, 0)
                .eq(StaffNoticeDO::getStatus, 0)
                .ne(StaffNoticeDO::getMessageType, 4)
                .eq(param.getStaffId() != null, StaffNoticeDO::getStaffId, param.getStaffId())
                .eq(param.getAgentId() != null, StaffNoticeDO::getAgentId, param.getAgentId())
                .eq(param.getManagerId() != null, StaffNoticeDO::getManagerId, param.getManagerId())
                .eq(param.getUserType() != null, StaffNoticeDO::getUserType, param.getUserType()).count();
        return Optional.fromNullable(count).or(0L).intValue();
    }

    @Override
    public StaffNoticeDO getByUidNid(Long userId, Long noticeId) {
        return lambdaQuery().eq(StaffNoticeDO::getStaffId, userId).eq(StaffNoticeDO::getNoticeId, noticeId).one();
    }

    @Override
    public List<StaffNoticeDO> listByNoticeIds(List<Long> noticeIds) {
        return lambdaQuery().in(StaffNoticeDO::getNoticeId, noticeIds).list();
    }

    @Override
    public StaffNoticeDO select(StaffNoticeSelectBO bo) {
        return getOne(new LambdaQueryWrapper<StaffNoticeDO>()
                .eq(bo.getMessageType() != null, StaffNoticeDO::getMessageType, bo.getMessageType())
                .eq(bo.getUserType() != null, StaffNoticeDO::getUserType, bo.getUserType())
                .eq(bo.getNoticeId() != null, StaffNoticeDO::getNoticeId, bo.getNoticeId()));
    }
}