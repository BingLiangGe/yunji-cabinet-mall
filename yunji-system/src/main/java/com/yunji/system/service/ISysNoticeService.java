package com.yunji.system.service;

import com.yunji.common.model.domain.SysNoticeDO;

import java.util.List;

/**
 * 公告 服务层
 *
 * @author yunji
 */
public interface ISysNoticeService {
    /**
     * 查询公告信息
     *
     * @param noticeId 公告ID
     * @return 公告信息
     */
    public SysNoticeDO selectNoticeById(Long noticeId);

    /**
     * 新增公告
     *
     * @param notice 公告信息
     * @return 结果
     */
    public boolean insertNotice(SysNoticeDO notice);

    /**
     * 修改公告
     *
     * @param notice 公告信息
     * @return 结果
     */
    public boolean updateNotice(SysNoticeDO notice);

    /**
     * 删除公告信息
     *
     * @param noticeId 公告ID
     * @return 结果
     */
    public boolean deleteNoticeById(Long noticeId);

    /**
     * 批量删除公告信息
     *
     * @param noticeIds 需要删除的公告ID
     * @return 结果
     */
    public boolean deleteNoticeByIds(Long[] noticeIds);

    List<SysNoticeDO> selectNoticeList(SysNoticeDO notice);
}
