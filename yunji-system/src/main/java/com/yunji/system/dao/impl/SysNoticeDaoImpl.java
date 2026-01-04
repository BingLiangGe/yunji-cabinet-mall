package com.yunji.system.dao.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.system.dao.ISysNoticeDao;
import com.yunji.system.mapper.ISysNoticeMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2024/12/14 16:51
 * @description : TODO
 **/
@Repository
public class SysNoticeDaoImpl extends BaseDaoImpl<ISysNoticeMapper, SysNoticeDO> implements ISysNoticeDao {


//    and syo.status = 0
//            <if test="noticeTitle != null and noticeTitle != ''">
//    AND syo.notice_title like concat('%', #{noticeTitle}, '%')
//            </if>
//            <if test="noticeType != null and noticeType != ''">
//    AND syo.notice_type = #{noticeType}
//            </if>
//            <if test="createBy != null and createBy != ''">
//    AND syo.create_by like concat('%', #{createBy}, '%')
//            </if>
//        </where>
//    order by syo.create_time desc

    @Override
    public List<SysNoticeDO> selectNoticeList(SysNoticeDO notice) {
        LambdaQueryWrapper<SysNoticeDO> q = new LambdaQueryWrapper<>();
        q.like(notice.getNoticeTitle() != null, SysNoticeDO::getNoticeTitle, notice.getNoticeTitle())
                .like(notice.getNoticeType() != null, SysNoticeDO::getNoticeType, notice.getNoticeType())
                .like(notice.getCreateBy() != null, SysNoticeDO::getCreateBy, notice.getCreateBy())
                .orderByDesc(SysNoticeDO::getCreateTime);
        return pageList(notice, q);
    }
}
