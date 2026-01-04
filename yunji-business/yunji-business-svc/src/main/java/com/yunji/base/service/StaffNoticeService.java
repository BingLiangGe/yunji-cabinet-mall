package com.yunji.base.service;

import com.yunji.base.bo.StaffNoticeQueryBO;
import com.yunji.base.bo.StaffNoticeSelectBO;
import com.yunji.base.consumer.BaseDataConsumer;
import com.yunji.base.dao.IStaffNoticeDao;
import com.yunji.base.dto.OperateReadDTO;
import com.yunji.base.params.MessageParam;
import com.yunji.base.vo.StaffNoticeVO;
import com.yunji.common.model.domain.StaffNoticeDO;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.system.context.SystemContext;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.List;


/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.staff.service.impl
 * @Title: StaffNoticeServiceImpl
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-15 09:13:34      V1.0        huaaotian       新建类
 */
@Service
public class StaffNoticeService {

    @Resource
    private BaseDataConsumer consumer;

    @Resource
    private IStaffNoticeDao staffNoticeDao;

//    public List<StaffNotice> search(StaffNotice staffNotice) {
//        List<StaffNotice> list = staffNoticeDao.search(staffNotice);
//        return BeanUtils.isNotNull(list) ? list : new ArrayList<>();
//    }

    /**
     * 新增员工系统消息
     *
     * @param staffNotice
     * @return
     */

    public boolean insertStaffNotice(StaffNoticeDO staffNotice) {
        return staffNoticeDao.save(staffNotice);
    }


    public boolean saveBatch(List<StaffNoticeDO> staffNoticeList) {
        return staffNoticeDao.saveBatch(staffNoticeList);
    }


    /**
     * 获取消息详细
     *
     * @param noticeId
     * @return
     */

    public StaffNoticeDO selectNoticeInfo(Long noticeId) {
        LoginInfo info = SystemContext.getUser();
        if (BeanUtils.isNull(info)) {
            return null;
        }
        return staffNoticeDao.getByUidNid(info.getUserId(), noticeId);
    }

    /**
     * 获取当前员工未读消息
     */

    public Integer selectUnread(MessageParam param) {
        Integer num = staffNoticeDao.sumUnread(param);
        Assert.isTrue(BeanUtils.isNotNull(num), "获取失败");
        return num;
    }

    /**
     * 一键已读当前员工消息
     */

    public void allRead(MessageParam param) {
        staffNoticeDao.allRead(param);
    }

    /**
     * 获取员工消息列表
     */
    public List<StaffNoticeVO> searchStaffNoticeList(MessageParam param) {
        return staffNoticeDao.listJoinStaffNotice(param);
    }

    public boolean updateStaffNotice(StaffNoticeDO staffNotice) {
        return staffNoticeDao.updateById(staffNotice);
    }


    public boolean updateReadStatus(OperateReadDTO dto) {
        return staffNoticeDao.updateReadStatus(dto);
    }


    public List<StaffNoticeDO> search(StaffNoticeQueryBO build) {
        return staffNoticeDao.search(build);
    }

    //FIXME NO SITE
    public List<SysNoticeDO> selectNoticeList(SysNoticeDO notice) {
        List<SysNoticeDO> sysNotices = consumer.selectNoticeList(notice);
        return sysNotices;
    }

    public StaffNoticeDO select(StaffNoticeSelectBO bo) {
        return staffNoticeDao.select(bo);
    }
}