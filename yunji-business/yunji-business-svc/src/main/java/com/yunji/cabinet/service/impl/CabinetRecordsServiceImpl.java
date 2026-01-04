package com.yunji.cabinet.service.impl;

import com.yunji.cabinet.dao.ICabinetRecordsDao;
import com.yunji.cabinet.domain.CabinetRecordsDO;
import com.yunji.cabinet.params.CabinetRecordsParam;
import com.yunji.cabinet.service.ICabinetRecordsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.service.impl
 * @FileName CabinetRecordsServiceImpl.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-04-13 12:07:58
 * @Description 智能柜接口实现
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-13 12:07:58		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Service
public class CabinetRecordsServiceImpl implements ICabinetRecordsService {

    @Resource
    ICabinetRecordsDao cabinetRecordsDao;

    /**
     * @return List<CabinetRecords> 操作日志记录列表
     * @Title search
     * @Desc 查询操作日志记录列表
     * @Date 2024-04-13 14:11:21
     * @Param records 操作日志记录
     */
    @Override
    public List<CabinetRecordsDO> search(CabinetRecordsParam param) {
        return cabinetRecordsDao.search(param);
    }

    /**
     * @return boolean 新增结果
     * @Title create
     * @Desc 新增操作日志记录
     * @Date 2024-04-13 14:11:46
     * @Param containerRecords 操作日志记录
     */
    @Override
    public boolean create(CabinetRecordsDO records) {
        return cabinetRecordsDao.save(records);
    }

    /**
     * @param param 过滤信息
     * @Title searchTableField
     * @Desc 匹配表字段信息
     * @Date 2024-09-09 14:56:41.314
     * @Return List<String> 匹配结果
     */
    @Override
    public List<String> searchTableField(CabinetRecordsParam param) {
        return cabinetRecordsDao.searchTableField(param);
    }
}
