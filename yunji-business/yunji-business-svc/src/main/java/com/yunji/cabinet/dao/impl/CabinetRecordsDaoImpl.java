package com.yunji.cabinet.dao.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yunji.cabinet.dao.ICabinetRecordsDao;
import com.yunji.cabinet.domain.CabinetRecordsDO;
import com.yunji.cabinet.mapper.CabinetRecordsMapper;
import com.yunji.cabinet.params.CabinetRecordsParam;
import com.yunji.common.annotation.DataScope;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class CabinetRecordsDaoImpl extends BaseDaoImpl<CabinetRecordsMapper, CabinetRecordsDO> implements ICabinetRecordsDao {

    @Resource
    CabinetRecordsMapper cabinetRecordsMapper;

    @DataScope
    @Override
    public List<CabinetRecordsDO> search(CabinetRecordsParam param) {
        return pageList(param,new LambdaQueryWrapper<CabinetRecordsDO>()
                .eq(BeanUtils.isNotNull(param.getAction()), CabinetRecordsDO::getAction, param.getAction())
                .eq(BeanUtils.isNotNull(param.getOperateType()), CabinetRecordsDO::getOperateType, param.getOperateType())
                .eq(BeanUtils.isNotNull(param.getUserType()), CabinetRecordsDO::getUserType, param.getUserType())
                .like(BeanUtils.isNotNull(param.getUserName()), CabinetRecordsDO::getUserName, param.getUserName())
                .like(BeanUtils.isNotNull(param.getSiteName()), CabinetRecordsDO::getSiteName, param.getSiteName())
                .like(BeanUtils.isNotNull(param.getProductName()), CabinetRecordsDO::getProductName, param.getProductName())
                .like(BeanUtils.isNotNull(param.getContainerName()), CabinetRecordsDO::getContainerName, param.getContainerName()).orderByDesc(CabinetRecordsDO::getOperateTime));
    }

    @Override
    public List<String> searchTableField(CabinetRecordsParam param) {
        return cabinetRecordsMapper.searchTableField(param);
    }
}
