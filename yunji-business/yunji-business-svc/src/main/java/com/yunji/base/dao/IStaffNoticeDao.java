package com.yunji.base.dao;

import com.yunji.base.bo.StaffNoticeQueryBO;
import com.yunji.base.bo.StaffNoticeSelectBO;
import com.yunji.base.dto.OperateReadDTO;
import com.yunji.base.params.MessageParam;
import com.yunji.base.vo.StaffNoticeVO;
import com.yunji.common.base.IBaseDao;
import com.yunji.common.model.domain.StaffNoticeDO;

import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.user.dao
 * @Title: IStaffNoticeDao
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-31 10:58:58      V1.0        huaaotian       新建类
 */

public interface IStaffNoticeDao extends IBaseDao<StaffNoticeDO> {

    boolean updateReadStatus(OperateReadDTO dto);

    void allRead(MessageParam param);

    List<StaffNoticeVO> listJoinStaffNotice(MessageParam param);

    List<StaffNoticeDO> search(StaffNoticeQueryBO build);

    Integer sumUnread(MessageParam param);

    StaffNoticeDO getByUidNid(Long userId, Long noticeId);

    List<StaffNoticeDO> listByNoticeIds(List<Long> noticeIds);

    StaffNoticeDO select(StaffNoticeSelectBO bo);
}