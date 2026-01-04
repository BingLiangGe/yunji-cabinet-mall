package com.yunji.cabinet.service;

import com.yunji.cabinet.domain.CabinetRecordsDO;
import com.yunji.cabinet.params.CabinetRecordsParam;

import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.service
 * @FileName ICabinetRecordsService.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-04-13 12:07:34
 * @Description 智能柜操作日志接口
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-13 12:07:34		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
public interface ICabinetRecordsService {
    /**
     * @return List<CabinetRecords> 操作日志记录列表
     * @Title search
     * @Desc 查询操作日志记录列表
     * @Date 2024-04-13 14:11:21
     * @Param records 操作日志记录
     */
    List<CabinetRecordsDO> search(CabinetRecordsParam records);


    /**
     * @return boolean 创建结果
     * @Title create
     * @Desc 创建操作日志记录
     * @Date 2024-04-13 14:11:46
     * @Param records 操作日志记录
     */
    boolean create(CabinetRecordsDO records);

    /**
     * @param param 过滤信息
     * @Title searchTableField
     * @Desc 匹配表字段信息
     * @Date 2024-09-09 14:56:41.314
     * @Return List<String> 匹配结果
     */
    List<String> searchTableField(CabinetRecordsParam param);
}
