package com.yunji.system.dao;

import com.yunji.common.base.IBaseDao;
import com.yunji.common.model.domain.SysNoticeDO;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2024/12/14 16:50
 * @description : TODO
 **/
public interface ISysNoticeDao extends IBaseDao<SysNoticeDO> {
    List<SysNoticeDO> selectNoticeList(SysNoticeDO notice);
}
