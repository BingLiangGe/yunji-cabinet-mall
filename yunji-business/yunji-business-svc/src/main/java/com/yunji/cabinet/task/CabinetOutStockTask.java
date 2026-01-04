package com.yunji.cabinet.task;

import cn.hutool.core.lang.Pair;
import com.yunji.base.context.BaseCache;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.common.enums.common.SmsTemplateEnum;
import com.yunji.common.model.dto.SmsDTO;
import com.yunji.system.business.SmsBusiness;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@Component("cabinetOutStockTask")
@RestController
@RequestMapping("/cabinetOutStockTask")
public class CabinetOutStockTask {

    @Resource
    ICabinetService cabinetService;
    @Resource
    SmsBusiness smsBusiness;

    @Transactional
    @GetMapping("/aa")
    public void fillCargo() {
        // 直接搜索出全部无货的货柜 再根据网点ID区分
        List<Pair<Long,Integer>> siteIds = cabinetService.countOutStockContainer();
        for (Pair<Long, Integer> param : siteIds) {
            String siteTel = BaseCache.getSiteTel(param.getKey());
            smsBusiness.send(new SmsDTO(siteTel,0, SmsTemplateEnum.OUT_STOCK.getTemplateType()));
        }
    }

}
