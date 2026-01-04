package com.yunji.cabinet.dao;

import com.yunji.cabinet.domain.MaintainDO;
import com.yunji.common.base.IBaseDao;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.dao
 * @Title: IMaintainDao
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-01 14:55:33      V1.0        huaaotian       新建类
 */

public interface IMaintainDao extends IBaseDao<MaintainDO> {

    MaintainDO select(MaintainDO maintain);
}