package com.yunji.cabinet.dao;

import com.yunji.cabinet.bo.CabinetCellListQueryBO;
import com.yunji.cabinet.bo.CabinetCellSelectQueryBO;
import com.yunji.cabinet.bo.CabinetCellUpdateBO;
import com.yunji.cabinet.bo.FillCargoBO;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.vo.CellProductCountVO;
import com.yunji.common.base.IBaseDao;

import java.time.LocalDateTime;
import java.util.List;

public interface ICabinetCellDao extends IBaseDao<CabinetCell> {
    boolean deleteByContainerIds(Long... ids);

    List<CabinetCell> searchCountCell(CabinetCellListQueryBO bo);

    boolean update(CabinetCellUpdateBO bo);

    int getRemainProduct(Long containerId);

    CabinetCell select(CabinetCellSelectQueryBO bo);

    boolean addProduct(Long cabinetId, Integer... nums);

    List<CellProductCountVO> countCellProduct(Long belongId);

    List<FillCargoBO> searchFillCargoCells(LocalDateTime localDateTime);

    List<CabinetCell> searchByContainerId(Long containerId);

    List<CabinetCell> search(CabinetCellListQueryBO bo);

    List<String> searchProductIdsByContainerId(List<Long> containerIds);
}
