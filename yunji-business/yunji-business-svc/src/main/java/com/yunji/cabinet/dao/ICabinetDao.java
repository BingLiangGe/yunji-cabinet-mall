package com.yunji.cabinet.dao;

import com.yunji.base.bo.ChangeBindBO;
import com.yunji.cabinet.bo.*;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.params.SpecificUpgradeCabinetParam;
import com.yunji.cabinet.vo.SpecificUpgradeCabinetVO;
import com.yunji.common.base.IBaseDao;
import com.yunji.storage.dto.StorageFiledDTO;
import cn.hutool.core.lang.Pair;

import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.dao
 * @Title: CabinetDao
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-24 13:58:56      V1.0        huaaotian       新建类
 */

public interface ICabinetDao extends IBaseDao<CabinetDO> {

    Long getBelongIdByContainerId(Long containerId);

    List<CabinetDO> search(CabinetListQueryBO bo);

    CabinetDO select(CabinetSelectQueryBo bo);

    boolean changeAgent(ChangeBindBO bo);

    boolean checkCabinet(CabinetCheckBO bo);

    boolean resetCabinetQrcode(Long cabinetId);

    int countCabinet(CabinetCountBO bo);

    List<String> searchTableField(StorageFiledDTO param);

    List<Long> searchContainerIdsBySiteId(Long siteId);

    CabinetDO getByQrcode(String qrCode);

    List<CabinetDO> specificUpgradeCabinetList(SpecificUpgradeCabinetBO bo);

    List<CabinetDO> specificUpgradeCabinetVOList(SpecificUpgradeCabinetParam param);

    List<Long> getContainerIdsBySiteId(Long siteId);

    List<Pair<Long, Integer>> countOutStockContainer();

    boolean isRepeatName(String containerName,Long containerId);
}