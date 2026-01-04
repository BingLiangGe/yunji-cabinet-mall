package com.yunji.cabinet.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.yunji.cabinet.domain.CabinetShapeDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.mapper
 * @FileName CabinetShapeMapper.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-04-01 19:50:14
 * @Description 货柜外形数据交互
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-01 19:50:14		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
public interface CabinetShapeMapper extends MPJBaseMapper<CabinetShapeDO> {
    /**
     * @param shape 外形过滤信息
     * @return List<CabinetShape> 货柜外形列表
     * @Title search
     * @Intro 查询货柜外形列表
     * @Date 2024-06-09 19:31:15.022
     */
    List<CabinetShapeDO> search(CabinetShapeDO shape);

    /**
     * @param ids 外形ID数组
     * @return List<CabinetShape> 货柜外形详情
     * @Title select
     * @Intro 获取货柜外形详情
     * @Date 2024-06-09 19:32:56.447
     */
    List<CabinetShapeDO> select(@Param("ids") Long... ids);

    /**
     * @param shape 货柜外形信息
     * @return int 创建记录数
     * @Title create
     * @Intro 创建货柜外形
     * @Date 2024-06-09 19:27:41.378
     */
    int create(CabinetShapeDO shape);

    /**
     * @param shape 货柜外形信息
     * @return int 更新记录数
     * @Title update
     * @Intro 更新货柜外形
     * @Date 2024-06-09 19:28:44.352
     */
    int update(CabinetShapeDO shape);

    /**
     * @param shape 货柜外形信息
     * @param ids   外形ID数组
     * @return int 删除记录数
     * @Title delete
     * @Intro 删除货柜外形
     * @Date 2024-06-09 19:29:22.555
     */
    int delete(@Param("bean") CabinetShapeDO shape, @Param("ids") Long... ids);
}
