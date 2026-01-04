package com.yunji.cabinet.business;

import com.yunji.cabinet.bo.CabinetCheckBO;
import com.yunji.cabinet.domain.CabinetShapeDO;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.cabinet.service.ICabinetShapeService;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.enums.common.ErrorEnum;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.business
 * @FileName CabinetShapeBusiness.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-06-06 16:04:31
 * @Description 货柜外形业务处理
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-06 16:04:31		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Component
public class CabinetShapeBusiness extends BaseBusiness {
    @Resource
    ICabinetService cabinetService;

    @Resource
    ICabinetShapeService shapeService;

    /**
     * @param shape 货柜过滤信息
     * @return List<CabinetShape> 货柜外形列表
     * @Title search
     * @Intro 查询货柜外形列表
     * @Date 2024-06-09 19:42:38.268
     */
    public List<CabinetShapeDO> search(CabinetShapeDO shape) {
        return shapeService.search(shape);
    }

    /**
     * @param id 货柜外形ID
     * @return CabinetShape 货柜外形详情
     * @Title select
     * @Intro 获取货柜外形详情
     * @Date 2024-06-09 19:45:34.976
     */
    public CabinetShapeDO select(Long id) {
        return shapeService.select(id);
    }

    /**
     * @param shape 货柜外形信息
     * @Title create
     * @Intro 创建货柜外形信息
     * @Date 2024-06-09 19:39:44.018
     */
    public Long create(CabinetShapeDO shape) {
        Assert.isTrue(shapeService.create(shape), "新增失败");
        return shape.getShapeId();
    }

    /**
     * @param shape 货柜外形信息
     * @Title update
     * @Intro 更新货柜外形信息
     * @Date 2024-06-09 19:39:13.004
     */
    public void update(CabinetShapeDO shape) {
        Assert.isTrue(shapeService.update(shape), "修改失败");
    }

    /**
     * @param ids 货柜外形ID数组
     * @Title delete
     * @Intro 删除货柜外形信息
     * @Date 2024-06-09 19:38:15.119
     */
    public void delete(Long... ids) {
        CabinetCheckBO bo = new CabinetCheckBO();
        bo.setShapeIds(ids);
        Assert.isTrue(cabinetService.checkCabinet(bo), ErrorEnum.CHECKED_711001.getText());
        Assert.isTrue(shapeService.delete(ids), "删除失败");
    }
}