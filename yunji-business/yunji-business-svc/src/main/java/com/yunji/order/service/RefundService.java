package com.yunji.order.service;

import com.yunji.order.bo.GetAuditApplyBO;
import com.yunji.order.bo.GetOrderRefundBO;
import com.yunji.order.dao.IRefundDao;
import com.yunji.order.domain.RefundDO;
import com.yunji.order.dto.RefundPageDTO;
import com.yunji.order.dto.RefundParam;
import com.yunji.order.vo.RefundVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * @Package com.yunji.order.service.impl
 * FileName:	RefundServiceImpl.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * Create at:   2024-04-21 21:25:05
 * Description:
 * 订单退款接口实现
 * Modification History:
 * Author					Date					Version         Description
 * -------------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-04-21 21:25:05     1.0             1.0 Version
 */
@Service
public class RefundService {
    @Resource
    private IRefundDao refundDao;

    public boolean createRefund(RefundDO refund) {
        return refundDao.save(refund);
    }

    public boolean updateRefund(RefundDO refund) {
        return refundDao.updateById(refund);
    }

    public boolean updateRefund(Long refundId, Integer newStatus, Integer... oldStatus) {
        return refundDao.updateRefundStatus(refundId, newStatus, Arrays.asList(oldStatus));
    }

    public RefundDO selectRefund(Long refundId) {
        return refundDao.getById(refundId);
    }

    public RefundDO selectRefund(String refundCode) {
        return refundDao.getByCode(refundCode);
    }

    public RefundDO getByOrderId(GetOrderRefundBO bo) {
        return refundDao.getByOrderId(bo);
    }

    public List<RefundVO> searchRefund(RefundPageDTO param) {
        return refundDao.refundPage(param);
    }

    public List<RefundDO> searchAuditRefund(GetAuditApplyBO bo) {
        return refundDao.listAuditRefund(bo);
    }

    public List<String> searchTableField(RefundParam param) {
        return refundDao.searchTableField(param);
    }

    public List<RefundDO> listByOrderId(Long orderId) {
        return refundDao.listByOrderId(orderId);
    }
}