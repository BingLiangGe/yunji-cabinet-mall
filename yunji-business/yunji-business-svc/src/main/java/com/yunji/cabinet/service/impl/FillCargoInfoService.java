package com.yunji.cabinet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yunji.cabinet.dao.IFillCargoInfoDao;
import com.yunji.cabinet.domain.FillCargoInfoDO;
import com.yunji.cabinet.dto.FillCargoDTO;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.service
 * @Title: FillCargoService
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-01 15:12:55      V1.0        huaaotian       新建类
 */
@Service
public class FillCargoInfoService {

    @Resource
    IFillCargoInfoDao fillCargoInfoDao;

    public boolean create(FillCargoInfoDO fillCargoInfo) {
        return fillCargoInfoDao.save(fillCargoInfo);
    }

    public List<FillCargoInfoDO> search(FillCargoDTO param) {
        return fillCargoInfoDao.pageList(param, new LambdaQueryWrapper<FillCargoInfoDO>()
                .eq(BeanUtils.isNotNull(param.getMaintainId()), FillCargoInfoDO::getMaintainId, param.getMaintainId()));
    }
}