package com.yunji.order.service;

import com.yunji.order.dao.IScaleDao;
import com.yunji.order.domain.ScaleDO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.service.impl
 * @Title: ScaleServiceImpl
 * @Description: 分润接口实现
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-27 19:55:28		V1.0			XiaoZhang		新建类
 */
@Service
public class ScaleService {
    @Autowired
    private IScaleDao scaleDao;


    /**
     * @param scaleId 分润ID
     * @return Scale 分润信息
     * @Title selectScale
     * @Desc 获取分润信息
     * @Date 2024-04-27 20:04:08.427
     */

    public ScaleDO selectScale(Long scaleId) {
        return scaleDao.getById(scaleId);
    }


    /**
     * @param scale 分润信息
     * @return boolean 创建结果
     * @Title createScale
     * @Desc 创建分润信息
     * @Date 2024-04-27 20:05:05.519
     */

    public boolean createScale(ScaleDO scale) {
        return scaleDao.save(scale);
    }

    /**
     * @param scale 分润信息
     * @return boolean 更新结果
     * @Title updateScale
     * @Desc 更新分润信息
     * @Date 2024-04-27 20:05:36.379
     */

    public boolean updateScale(ScaleDO scale) {
        return scaleDao.updateById(scale);
    }

    public boolean deleteScale(Integer... ids) {
        // return scaleMapper.deleteScale(scale, ids) > 0;
        return scaleDao.removeByIds(Arrays.asList(ids));
    }
}