package com.yunji.cabinet.service.impl;

import com.yunji.cabinet.bo.CabinetShapeBO;
import com.yunji.cabinet.dao.ICabinetShapeDao;
import com.yunji.cabinet.domain.CabinetShapeDO;
import com.yunji.cabinet.service.ICabinetShapeService;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.service.impl
 * @FileName CabinetShapeServiceImpl.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-04-01 10:02:33
 * @Description 货柜外形接口实现
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-04-01 10:02:33		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Service
public class CabinetShapeServiceImpl implements ICabinetShapeService {

    @Resource
    private ICabinetShapeDao cabinetShapeDao;

    /**
     * @param shape 货柜过滤信息
     * @return List<CabinetShape> 货柜外形列表
     * @Title search
     * @Intro 查询货柜外形列表
     * @Date 2024-06-09 19:42:38.268
     */
    @Override
    public List<CabinetShapeDO> search(CabinetShapeDO shape) {
        CabinetShapeBO bo = new CabinetShapeBO();
        BeanUtils.clone(shape, bo);
        return cabinetShapeDao.search(bo);
    }

    /**
     * @param id 货柜外形ID
     * @return CabinetShape 货柜外形详情
     * @Title select
     * @Intro 获取货柜外形详情
     * @Date 2024-06-09 19:45:34.976
     */
    @Override
    public CabinetShapeDO select(Long id) {
        return cabinetShapeDao.getById(id);
    }

    /**
     * @param shape 货柜外形信息
     * @return boolean 创建结果
     * @Title create
     * @Intro 创建货柜外形信息
     * @Date 2024-06-09 19:39:44.018
     */
    @Override
    public boolean create(CabinetShapeDO shape) {
        return cabinetShapeDao.save(shape);
    }

    /**
     * @param shape 货柜外形信息
     * @return boolean 更新结果
     * @Title update
     * @Intro 更新货柜外形信息
     * @Date 2024-06-09 19:39:13.004
     */
    @Override
    public boolean update(CabinetShapeDO shape) {
        return cabinetShapeDao.updateById(shape);
    }

    /**
     * @param ids 货柜外形ID数组
     * @return boolean 删除结果
     * @Title delete
     * @Intro 删除货柜外形信息
     * @Date 2024-06-09 19:38:15.119
     */
    @Override
    public boolean delete(Long... ids) {
        return cabinetShapeDao.removeByIds(Arrays.asList(ids));
    }

}
