package com.yunji.cabinet.dao;

import com.yunji.cabinet.bo.BindCodeRemoteBO;
import com.yunji.cabinet.bo.BindCodeSelectQueryBO;
import com.yunji.cabinet.domain.BindCodeDO;
import com.yunji.common.base.IBaseDao;

public interface IBindCodeDao extends IBaseDao<BindCodeDO> {
    boolean delete(BindCodeRemoteBO bo);

    BindCodeDO select(BindCodeSelectQueryBO bo);
}
