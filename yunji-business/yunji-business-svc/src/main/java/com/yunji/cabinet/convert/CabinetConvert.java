package com.yunji.cabinet.convert;


import com.yunji.cabinet.bo.CabinetBO;
import com.yunji.cabinet.bo.CabinetCellBO;
import com.yunji.cabinet.bo.CabinetCellListQueryBO;
import com.yunji.cabinet.consumer.CabinetConsumer;
import com.yunji.cabinet.dao.ICabinetCellDao;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.vo.CabinetCellVO;
import com.yunji.cabinet.vo.SpecificUpgradeCabinetVO;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.product.bo.ProductBelongBO;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.List;

public class CabinetConvert {

    public static List<CabinetCellVO> BOToVO(List<CabinetCellBO> boList) {
        List<CabinetCellVO> voList = new ArrayList<CabinetCellVO>();
        for (CabinetCellBO bo : boList) {
            CabinetCellVO vo = new CabinetCellVO();
            CabinetCell cell = bo.getCell();
            ProductBelongBO productBelongBO = bo.getProductBelongBO();
            BeanUtils.clone(cell, vo);
            BeanUtils.clone(productBelongBO, vo);
            voList.add(vo);
        }

        return voList;
    }

    public static List<CabinetCellBO> cellDomainToBO(List<CabinetCell> cellList, Long belongId, CabinetConsumer cabinetConsumer) {
        List<CabinetCellBO> boList = new ArrayList<>();
        for (CabinetCell cell : cellList) {
            CabinetCellBO cellBO = new CabinetCellBO();
            Long productId = cell.getProductId();
            ProductBelongBO bo = cabinetConsumer.getProductById(productId, belongId);
            cellBO.setCell(cell);
            cellBO.setProductBelongBO(bo);
            boList.add(cellBO);
        }
        return boList;
    }

    public static CabinetBO domainTOBO(CabinetDO cabinet, ICabinetCellDao cabinetCellDao) {
        if (cabinet == null) {
            return null;
        }
        CabinetBO bo = new CabinetBO();
        List<CabinetCell> cellList = cabinetCellDao.search(CabinetCellListQueryBO.builder().containerId(cabinet.getContainerId()).build());
        bo.setCabinet(cabinet);
        bo.setCellList(cellList);
        return bo;
    }

    public static List<CabinetBO> domainTOBOList(List<CabinetDO> list, ICabinetCellDao cabinetCellDao) {
        List<CabinetBO> boList = new ArrayList<>();
        for (CabinetDO cabinet : list) {
            CabinetBO bo = domainTOBO(cabinet, cabinetCellDao);
            boList.add(bo);
        }
        return boList;
    }

    public static List<SpecificUpgradeCabinetVO> domainTOSpecificList(List<CabinetDO> list) {
        List<SpecificUpgradeCabinetVO> voList = new ArrayList<>();
        for (CabinetDO cabinetDO : list) {
            SpecificUpgradeCabinetVO vo = new SpecificUpgradeCabinetVO();
            BeanUtils.clone(cabinetDO,vo);
            vo.setSiteName(cabinetDO.getManagerName());
            voList.add(vo);
        }
        return voList;
    }
}
