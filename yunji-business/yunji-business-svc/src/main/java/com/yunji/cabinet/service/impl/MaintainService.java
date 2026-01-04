package com.yunji.cabinet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yunji.cabinet.dao.IMaintainDao;
import com.yunji.cabinet.domain.MaintainDO;
import com.yunji.cabinet.engine.MaintainConvert;
import com.yunji.cabinet.params.MaintainParam;
import com.yunji.cabinet.vo.MaintainVO;
import com.yunji.common.utils.bean.BeanUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.service.impl
 * @Title: MaintainService
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-01 15:00:17      V1.0        huaaotian       新建类
 */
@Service
@Slf4j
public class MaintainService {

    @Resource
    IMaintainDao maintainDao;

    public MaintainDO select(MaintainDO maintain) {
        return maintainDao.select(maintain);
    }

    public boolean create(MaintainDO create) {
        return maintainDao.save(create);
    }

    public boolean update(MaintainDO maintain) {
        return maintainDao.updateById(maintain);
    }

    public List<MaintainVO> searchPageList(MaintainParam param) {
        List<MaintainDO> maintainList = maintainDao.pageList(param, new LambdaQueryWrapper<MaintainDO>()
                .eq(BeanUtils.isNotNull(param.getContainerId()), MaintainDO::getContainerId, param.getContainerId())
                .eq(BeanUtils.isNotNull(param.getMaintainType()), MaintainDO::getMaintainType, param.getMaintainType())
                .orderByDesc(MaintainDO::getCreateTime));
        return MaintainConvert.convertVO(maintainList);
    }
}