package com.yunji.cabinet.task;

import com.yunji.cabinet.bo.CabinetListQueryBO;
import com.yunji.cabinet.business.HardwareInteract;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.common.constant.LogicCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Component("versionTask")
@Slf4j
public class VersionTask {

    @Resource
    ICabinetService cabinetService;

    @Resource
    HardwareInteract interact;

    @Transactional
    public void versionTask(){
        CabinetListQueryBO bo = new CabinetListQueryBO();
        bo.setVersionBind(LogicCode.NO);
        bo.setWhetherBind(Boolean.TRUE);
        // 所有未获取版本的货柜
        List<CabinetDO> boList = cabinetService.search(bo);

        for (CabinetDO cabinet : boList) {
            interact.version(cabinet.getChipImei());
        }

    }
}
