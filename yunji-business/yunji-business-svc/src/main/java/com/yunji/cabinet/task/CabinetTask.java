package com.yunji.cabinet.task;

import com.yunji.base.context.BaseCache;
import com.yunji.base.enums.StaffNoticeTypes;
import com.yunji.cabinet.bo.CabinetBO;
import com.yunji.cabinet.bo.CabinetCellUpdateBO;
import com.yunji.cabinet.bo.CabinetListQueryBO;
import com.yunji.cabinet.bo.FillCargoBO;
import com.yunji.cabinet.consumer.CabinetConsumer;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.service.ICabinetCellService;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.domain.StaffDO;
import com.yunji.common.model.domain.StaffNoticeDO;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.common.utils.StringUtils;
import com.yunji.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.task
 * @Title: cabinetTask
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-02 11:00:55      V1.0        huaaotian       新建类
 */
@Component("cabinetTask")
@RestController
@RequestMapping("/cabinetTask")
public class CabinetTask {

    @Resource
    ICabinetService cabinetService;

    @Resource
    CabinetConsumer cabinetConsumer;

    @Resource
    ICabinetCellService cabinetCellService;

    @Resource
    ICabinetCellService cellService;

    private static final String MESSAGE = "{}名下的货柜名称为{}的货柜,当前{}号格子已经超出三天时间未进行补货,请及时补货,谢谢!";

    @Transactional
    @GetMapping("/aa")
    public void fillCargo() {
        // 找到所有 绑定的货柜
        CabinetListQueryBO bo = new CabinetListQueryBO();
        bo.setWhetherBind(true);
        List<CabinetBO> boList = cabinetService.searchList(bo);
        Map<Long, CabinetDO> cabinetMap = new HashMap<>();
        Map<Long, List<CabinetCell>> cabinetCellMap = new HashMap<>();
        for (CabinetBO cabinetBO : boList) {
            CabinetDO cabinet = cabinetBO.getCabinet();
            List<CabinetCell> cellList = cabinetBO.getCellList();
            cabinetMap.put(cabinet.getContainerId(), cabinet);
            cabinetCellMap.put(cabinet.getContainerId(), cellList);
        }

        // 找到三天以上未补货的格子
        List<FillCargoBO> cells = cellService.searchFillCargoCells();
        // 发信息时间小于未补货时间才会发消息
        Map<Long, StringBuilder> cellMap = new HashMap<>();
        List<CabinetCellUpdateBO> cellList = new ArrayList<>();

        for (FillCargoBO cell : cells) {
            StringBuilder str = new StringBuilder();
            Long containerId = cell.getContainerId();

            CabinetCellUpdateBO update = new CabinetCellUpdateBO();
            update.setCellId(cell.getCellId());
            update.setSendStatus(LogicCode.YES);
            cellList.add(update);

            if (cellMap.containsKey(containerId)) {
                StringBuilder stringBuilder = cellMap.get(containerId);
                stringBuilder.append(",").append(cell.getOrdinal());
                continue;
            }
            str.append(cell.getOrdinal());
            cellMap.put(containerId, str);
        }

        // 发送消息
        List<StaffNoticeDO> createList = new ArrayList<>();
        for (Map.Entry<Long, StringBuilder> entry : cellMap.entrySet()) {
            List<StaffNoticeDO> noticeList = new ArrayList<>();
            Long containerId = entry.getKey();
            StringBuilder ordinals = entry.getValue();

            CabinetDO cabinet = cabinetMap.get(containerId);

            List<CabinetCell> cabinetCellList = cabinetCellMap.get(containerId);
            int empty = 0;
            for (CabinetCell cell : cabinetCellList) {
                if (Objects.equals(LogicCode.NO, cell.getStatus())) {
                    empty++;
                }
            }

            SysNoticeDO sysNotice = new SysNoticeDO();
            BeanUtils.copyExcludeBase(cabinet, sysNotice);
            sysNotice.setNoticeTitle("超三天未补货提醒");
            sysNotice.setNoticeType("1");
            sysNotice.setNoticeContent(StringUtils.format(MESSAGE, BaseCache.getSiteName(cabinet.getManagerId()), cabinet.getContainerName(), ordinals));
            sysNotice.setCurrentOrdinal(entry.getValue().toString());
            sysNotice.setEmptyCellNums(empty);
            Assert.isTrue(cabinetConsumer.insertSysNotice(sysNotice), "新增失败");

            StaffNoticeDO pNotice = new StaffNoticeDO();
            pNotice.setUserType(RoleTypes.PLATE.getCode());
            noticeList.add(pNotice);

            StaffNoticeDO aNotice = new StaffNoticeDO();
            aNotice.setUserType(RoleTypes.AGENT.getCode());
            aNotice.setAgentId(cabinet.getAgentId());
            noticeList.add(aNotice);

            StaffNoticeDO sNotice = new StaffNoticeDO();
            sNotice.setUserType(RoleTypes.SITE.getCode());
            sNotice.setAgentId(cabinet.getAgentId());
            sNotice.setManagerId(cabinet.getManagerId());
            noticeList.add(sNotice);

            //获取代理员工列表
            List<StaffDO> staffList = cabinetConsumer.listByManagerId(cabinet.getManagerId());

            for (StaffDO param : staffList) {
                StaffNoticeDO staffNotice = new StaffNoticeDO();
                staffNotice.setStaffId(param.getId());
                staffNotice.setAgentId(cabinet.getAgentId());
                staffNotice.setSiteId(cabinet.getManagerId());
                staffNotice.setManagerId(cabinet.getManagerId());
                staffNotice.setUserType(RoleTypes.STAFF.getCode());
                noticeList.add(staffNotice);
            }

            for (StaffNoticeDO notice : noticeList) {
                notice.setNoticeId(sysNotice.getNoticeId());
                notice.setMessageType(StaffNoticeTypes.CAPTURE_WARM.getCode());
                notice.setReadStatus(LogicCode.NO);
                notice.setStatus(LogicCode.NO);
            }

            createList.addAll(noticeList);
        }

        for (CabinetCellUpdateBO cell : cellList) {
            Assert.isTrue(cabinetCellService.update(cell), "跟新失败");
        }

        for (StaffNoticeDO notice : createList) {
            Assert.isTrue(cabinetConsumer.insertStaffNotice(notice), "新增失败");
        }

    }

}