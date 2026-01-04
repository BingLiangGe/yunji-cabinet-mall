package com.yunji.cabinet.dao;

import com.yunji.cabinet.domain.CabinetRecordsDO;
import com.yunji.cabinet.params.CabinetRecordsParam;
import com.yunji.common.annotation.DataScope;
import com.yunji.common.base.IBaseDao;
import com.yunji.common.constant.PermissionTypeConstant;

import java.util.List;

public interface ICabinetRecordsDao extends IBaseDao<CabinetRecordsDO> {
    @DataScope(PermissionTypeConstant.DATA_SCOPE_BELONG)
    List<CabinetRecordsDO> search(CabinetRecordsParam param);

    List<String> searchTableField(CabinetRecordsParam param);
}
