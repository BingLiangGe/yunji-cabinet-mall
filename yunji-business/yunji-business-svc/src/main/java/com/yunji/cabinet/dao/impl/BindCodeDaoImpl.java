package com.yunji.cabinet.dao.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yunji.cabinet.bo.BindCodeRemoteBO;
import com.yunji.cabinet.bo.BindCodeSelectQueryBO;
import com.yunji.cabinet.dao.IBindCodeDao;
import com.yunji.cabinet.domain.BindCodeDO;
import com.yunji.cabinet.mapper.BindCodeMapper;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Repository;

@Repository
public class BindCodeDaoImpl extends BaseDaoImpl<BindCodeMapper, BindCodeDO> implements IBindCodeDao {
    @Override
    public boolean delete(BindCodeRemoteBO bo) {
        return remove(new LambdaQueryWrapper<BindCodeDO>()
                .eq(BeanUtils.isNotNull(bo.getChipSn()), BindCodeDO::getChipSn, bo.getChipSn())
                .eq(BeanUtils.isNotNull(bo.getRandomCode()), BindCodeDO::getRandomCode, bo.getRandomCode()));
    }

    @Override
    public BindCodeDO select(BindCodeSelectQueryBO bo) {
        return getOne(new LambdaQueryWrapper<BindCodeDO>()
                .eq(BeanUtils.isNotNull(bo.getChipSn()), BindCodeDO::getChipSn, bo.getChipSn())
                .eq(BeanUtils.isNotNull(bo.getRandomCode()), BindCodeDO::getRandomCode, bo.getRandomCode()));
    }
}
