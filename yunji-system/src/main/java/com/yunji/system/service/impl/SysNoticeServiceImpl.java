package com.yunji.system.service.impl;

import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.system.dao.ISysNoticeDao;
import com.yunji.system.service.ISysNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * 公告 服务层实现
 *
 * @author yunji
 */
@Service
public class SysNoticeServiceImpl implements ISysNoticeService {
    @Autowired
    private ISysNoticeDao sysNoticeDao;

    /**
     * 查询公告信息
     *
     * @param noticeId 公告ID
     * @return 公告信息
     */
    @Override
    public SysNoticeDO selectNoticeById(Long noticeId) {
        return sysNoticeDao.getById(noticeId);
    }

    /**
     * 新增公告
     *
     * @param notice 公告信息
     * @return 结果
     */
    @Override
    public boolean insertNotice(SysNoticeDO notice) {
        return sysNoticeDao.save(notice);
    }

    /**
     * 修改公告
     *
     * @param notice 公告信息
     * @return 结果
     */
    @Override
    public boolean updateNotice(SysNoticeDO notice) {
        return sysNoticeDao.updateById(notice);
    }

    /**
     * 删除公告对象
     *
     * @param noticeId 公告ID
     * @return 结果
     */
    @Override
    public boolean deleteNoticeById(Long noticeId) {
        return sysNoticeDao.removeById(noticeId);
    }

    /**
     * 批量删除公告信息
     *
     * @param noticeIds 需要删除的公告ID
     * @return 结果
     */
    @Override
    public boolean deleteNoticeByIds(Long[] noticeIds) {
        return sysNoticeDao.removeBatchByIds(Arrays.asList(noticeIds));
    }

    @Override
    public List<SysNoticeDO> selectNoticeList(SysNoticeDO notice) {
        return sysNoticeDao.selectNoticeList(notice);
    }


}
