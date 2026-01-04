package com.yunji.system.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.common.model.domain.SysNoticeDO;

import java.util.List;

/**
 * 通知公告表 数据层
 *
 * @author yunji
 */
public interface ISysNoticeMapper extends MPJBaseMapper<SysNoticeDO> {
    /**
     * 查询公告信息
     *
     * @param noticeId 公告ID
     * @return 公告信息
     */
    public SysNoticeDO selectNoticeById(Long noticeId);

    /**
     * 查询公告列表
     *
     * @param notice 公告信息
     * @return 公告集合
     */
    public List<SysNoticeDO> selectNoticeList(SysNoticeDO notice);

    /**
     * 新增公告
     *
     * @param notice 公告信息
     * @return 结果
     */
    public int insertNotice(SysNoticeDO notice);

    /**
     * 修改公告
     *
     * @param notice 公告信息
     * @return 结果
     */
    public int updateNotice(SysNoticeDO notice);

    /**
     * 批量删除公告
     *
     * @param noticeId 公告ID
     * @return 结果
     */
    public int deleteNoticeById(Long noticeId);

    /**
     * 批量删除公告信息
     *
     * @param noticeIds 需要删除的公告ID
     * @return 结果
     */
    public int deleteNoticeByIds(Long[] noticeIds);

}
