package com.yunji.cabinet.dao.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yunji.cabinet.dao.IMaintainDao;
import com.yunji.cabinet.domain.MaintainDO;
import com.yunji.cabinet.mapper.IMaintainMapper;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Repository;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.dao.impl
 * @Title: MaintainDaoImpl
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-01 14:55:46      V1.0        huaaotian       新建类
 */
@Repository
public class MaintainDaoImpl extends BaseDaoImpl<IMaintainMapper, MaintainDO> implements IMaintainDao {

    @Override
    public MaintainDO select(MaintainDO maintain) {
        return getOne(new LambdaQueryWrapper<MaintainDO>()
                .eq(BeanUtils.isNotNull(maintain.getContainerId()), MaintainDO::getContainerId, maintain.getContainerId())
                .eq(BeanUtils.isNotNull(maintain.getMaintainType()), MaintainDO::getMaintainType, maintain.getMaintainType())
                .eq(BeanUtils.isNotNull(maintain.getMaintainStatus()), MaintainDO::getMaintainStatus, maintain.getMaintainStatus()));
    }
}