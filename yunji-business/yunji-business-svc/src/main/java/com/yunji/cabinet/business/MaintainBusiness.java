package com.yunji.cabinet.business;

import com.yunji.cabinet.params.MaintainParam;
import com.yunji.cabinet.service.impl.MaintainService;
import com.yunji.cabinet.vo.MaintainVO;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.business
 * @Title: MaintainBusiness
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-01 15:18:55      V1.0        huaaotian       新建类
 */
@Component
public class MaintainBusiness {

    @Resource
    MaintainService maintainService;

    public List<MaintainVO> searchPageList(MaintainParam param) {
        return maintainService.searchPageList(param);
    }
}