package com.yunji.base.business;

import com.yunji.base.consumer.BaseDataConsumer;
import com.yunji.base.context.BaseCache;
import com.yunji.base.dto.OperateReadDTO;
import com.yunji.base.params.MessageParam;
import com.yunji.base.service.StaffNoticeService;
import com.yunji.base.vo.StaffNoticeVO;
import com.yunji.cabinet.bo.CabinetBO;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.vo.CabinetCellVO;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.domain.StaffNoticeDO;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.product.bo.ProductBelongBO;
import com.yunji.system.context.SystemContext;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.user.business
 * @Title: MessageBusiness
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-06-21 11:13:08      V1.0        huaaotian       新建类
 */
@Component
public class MessagesBusiness {


    @Resource
    private StaffNoticeService staffNoticeService;


    @Resource
    private BaseDataConsumer consumer;


    public List<StaffNoticeVO> search(MessageParam param) {
        MessageParam messageParam = this.fillParam();
        messageParam.setNoticeType(param.getNoticeType());
        LoginInfo user = SystemContext.getUser();
        param.setUserType(user.getUserType());
        return staffNoticeService.searchStaffNoticeList(messageParam);
    }

    /**
     * 获取未读消息个数
     */
    public Integer selectUnread() {
        return staffNoticeService.selectUnread(this.fillParam());
    }

    /**
     * 一键已读
     */
    public void allRead() {
        staffNoticeService.allRead(this.fillParam());
    }

    /**
     * @param noticeId 通知信息ID
     * @Title selectNoticeInfo
     * @Desc 获取通知信息详情
     * @Date 2024-09-06 10:22:28.695
     * @Return StaffNotice 通知信息
     */
    public StaffNoticeVO selectNoticeInfo(Long noticeId) {
        StaffNoticeDO staffNotice = staffNoticeService.selectNoticeInfo(noticeId);
        StaffNoticeVO staffNoticeVO = new StaffNoticeVO();
        BeanUtils.clone(staffNotice, staffNoticeVO);
        SysNoticeDO notice = consumer.getNoticeById(noticeId);
        Assert.isTrue(BeanUtils.isNotNull(notice), "未找到消息信息");
        BeanUtils.clone(notice, staffNoticeVO);
        // 获取当时有商品货柜格子
        String currentOrdinal = notice.getCurrentOrdinal();
        Long cabinetId = notice.getContainerId();
        CabinetBO bo = consumer.selectCabinet(cabinetId);

        Assert.isTrue(BeanUtils.isNotNull(bo), "未找到货柜信息");
        CabinetDO cabinet = bo.getCabinet();
        List<CabinetCell> cells = bo.getCellList();
        List<CabinetCellVO> voList = new ArrayList<>();
        // 更改当时货柜格子的状态
        for (CabinetCell cell : cells) {
            CabinetCellVO vo = new CabinetCellVO();
            ProductBelongBO productBO = consumer.selectProduct(cabinet.getBelongId(), cell.getProductId());
            BeanUtils.clone(productBO, vo);
            BeanUtils.clone(cell, vo);
            if (BeanUtils.isNull(currentOrdinal)) {
                vo.setStatus(0);
            } else {
                if (currentOrdinal.contains(String.valueOf(cell.getOrdinal()))) {
                    vo.setStatus(1);
                } else {
                    vo.setStatus(0);
                }
            }
            voList.add(vo);
        }
        staffNoticeVO.setCells(voList);
        staffNoticeVO.setSiteName(BaseCache.getSiteName(cabinet.getManagerId()));
        return staffNoticeVO;
    }


    /**
     * @Title operateRead
     * @Desc 操作阅读
     * @Date 2024-10-31 10:43:39.243
     * @Return boolean
     */
    public boolean operateRead(OperateReadDTO dto) {
        return staffNoticeService.updateReadStatus(dto);
    }

    /**
     * ------------------------------------------ 校验/赋值/消息处理 ------------------------------------------
     */

    private MessageParam fillParam() {
        LoginInfo user = SystemContext.getUser();
        Long userId = user.getUserId();
        String userType = user.getUserType();
        MessageParam param = MessageParam.builder().build();
        param.setUserType(userType);
        if (RoleTypes.AGENT.getCode().equals(userType)) {
            param.setAgentId(userId);
        }
        if (RoleTypes.SITE.getCode().equals(userType)) {
            param.setManagerId(userId);
        }
        if (RoleTypes.STAFF.getCode().equals(userType)) {
            param.setStaffId(userId);
            param.setManagerId(user.getSiteId());
        }
        return param;
    }

}