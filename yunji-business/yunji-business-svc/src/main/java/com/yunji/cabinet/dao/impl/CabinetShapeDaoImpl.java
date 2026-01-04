package com.yunji.cabinet.dao.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yunji.cabinet.bo.CabinetShapeBO;
import com.yunji.cabinet.dao.ICabinetShapeDao;
import com.yunji.cabinet.domain.CabinetShapeDO;
import com.yunji.cabinet.mapper.CabinetShapeMapper;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CabinetShapeDaoImpl extends BaseDaoImpl<CabinetShapeMapper, CabinetShapeDO> implements ICabinetShapeDao {
    @Override
    public List<CabinetShapeDO> search(CabinetShapeBO bo) {
        return list(new LambdaQueryWrapper<CabinetShapeDO>()
                .like(BeanUtils.isNotNull(bo.getShapeName()), CabinetShapeDO::getShapeName, bo.getShapeName())
                .eq(BeanUtils.isNotNull(bo.getNums()), CabinetShapeDO::getNums, bo.getNums()));
    }
}
