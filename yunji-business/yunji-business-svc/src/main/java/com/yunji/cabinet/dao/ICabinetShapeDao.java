package com.yunji.cabinet.dao;

import com.yunji.cabinet.bo.CabinetShapeBO;
import com.yunji.cabinet.domain.CabinetShapeDO;
import com.yunji.common.base.IBaseDao;

import java.util.List;

public interface ICabinetShapeDao extends IBaseDao<CabinetShapeDO> {
    List<CabinetShapeDO> search(CabinetShapeBO bo);
}
