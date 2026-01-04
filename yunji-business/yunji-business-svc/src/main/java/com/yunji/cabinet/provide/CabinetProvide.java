package com.yunji.cabinet.provide;

import com.yunji.base.bo.ChangeBindBO;
import com.yunji.cabinet.bo.*;
import com.yunji.cabinet.business.CabinetBusiness;
import com.yunji.cabinet.dao.ICabinetDao;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.service.ICabinetCellService;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.cabinet.vo.CellProductCountVO;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.provide
 * @Title: CabinetProvide
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-26 10:02:22      V1.0        huaaotian       新建类
 */
@Component
public class CabinetProvide {

    @Resource
    ICabinetService cabinetService;

    @Resource
    ICabinetCellService cabinetCellService;

    @Resource
    CabinetBusiness cabinetBusiness;

    @Resource
    ICabinetDao cabinetDao;

    public CabinetCellBO getCabinetCell(CabinetCellSelectQueryBO bo) {
        return cabinetBusiness.convertCellPrice(bo);
    }

//    public Map<Long, Long> countCabinet(String filed) {
//        List<Map<String, Object>> mapList = cabinetDao.countCabinet(filed);
//
//        Map<Long, Long> countMap = new HashMap<>();
//        for (Map<String, Object> map : mapList) {
//            Long id = (Long) map.get(filed);
//            Long containerNums = (Long) map.get("containerNums");
//
//            countMap.put(id, containerNums);
//
//        }
//        return countMap;
//    }

    public List<CellProductCountVO> countCellProduct(Long belongId) {
        return cabinetCellService.countCellProduct(belongId);
    }

    public List<CabinetCell> getCabinetCellByCabinetId(Long cabinetId) {
        return cabinetCellService.searchByContainerId(cabinetId);
    }

    public CabinetBO selectCabinet(CabinetSelectQueryBo bo) {
        return cabinetService.select(bo);
    }

    public CabinetBO selectCabinet(Long containerId) {
        return cabinetService.select(containerId);
    }


    public void changeCabinetAgent(ChangeBindBO bo) {
        cabinetService.changeAgent(bo);
    }

    public List<CabinetBO> searchList(CabinetListQueryBO bo) {
        return cabinetService.searchList(bo);
    }

    public CabinetDO getCabinetByQrcode(String qrCode) {
        return cabinetService.getByQrcode(qrCode);
    }
}