package com.yunji.cabinet.service;

import com.yunji.cabinet.domain.CabinetShapeDO;

import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.service
 * @FileName ICabinetShapeService.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-04-01 18:05:18
 * @Description 货柜外形接口
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-04-01 18:05:18		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
public interface ICabinetShapeService {
    /**
     * @param shape 货柜过滤信息
     * @return List<CabinetShape> 货柜外形列表
     * @Title search
     * @Intro 查询货柜外形列表
     * @Date 2024-06-09 19:42:38.268
     */
    List<CabinetShapeDO> search(CabinetShapeDO shape);


    /**
     * @param id 货柜外形ID
     * @return CabinetShape 货柜外形详情
     * @Title select
     * @Intro 获取货柜外形详情
     * @Date 2024-06-09 19:45:34.976
     */
    CabinetShapeDO select(Long id);

    /**
     * @param shape 货柜外形信息
     * @return boolean 创建结果
     * @Title create
     * @Intro 创建货柜外形信息
     * @Date 2024-06-09 19:39:44.018
     */
    boolean create(CabinetShapeDO shape);

    /**
     * @param shape 货柜外形信息
     * @return boolean 更新结果
     * @Title update
     * @Intro 更新货柜外形信息
     * @Date 2024-06-09 19:39:13.004
     */
    boolean update(CabinetShapeDO shape);

    /**
     * @param ids 货柜外形ID数组
     * @return boolean 删除结果
     * @Title delete
     * @Intro 删除货柜外形信息
     * @Date 2024-06-09 19:38:15.119
     */
    boolean delete(Long... ids);
}
