package com.yunji.order.task;

import com.yunji.base.enums.AuditStatus;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.order.bo.GetAuditApplyBO;
import com.yunji.order.business.PayoutBusiness;
import com.yunji.order.business.RefundBusiness;
import com.yunji.order.business.remote.AlibabaPayable;
import com.yunji.order.business.remote.WechatPayable;
import com.yunji.order.domain.PayoutDO;
import com.yunji.order.domain.RefundDO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.order.compensate
 * @FileName TradeTask.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-05-11 14:43:13
 * @Description 交易补偿处理
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-05-11 14:43:13		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Component("tradeTask")
public class TradeTask {
    private static final Logger logs = LoggerFactory.getLogger(TradeTask.class);

    @Resource
    private PayoutBusiness payoutBusiness;

    @Resource
    private RefundBusiness refundBusiness;

    @Resource
    private AlibabaPayable alibabaPayable;

    @Resource
    private WechatPayable wechatPayable;

    public void refund() {
        List<RefundDO> list = refundBusiness.searchAuditRefund(new GetAuditApplyBO(AuditStatus.REJECT.getCode(),
                TimeUtils.toDate(LocalDate.now().minusDays(1L))));
        if (BeanUtils.isNull(list)) {
            return;
        }
        for (RefundDO refund : list) {
            logs.info("【订单退款】退款信息:{}", refund);
            Long refundId = refund.getRefundId();
            try {
                wechatPayable.searchRefund(refund.getRefundCode());
                refundBusiness.callback(refund);
                logs.info("【订单退款】退款{}处理成功", refundId);
            } catch (Exception e) {
                logs.error("【订单退款】退款{}处理失败", refundId, e);
            }
        }
    }

    public void payout() {
        List<PayoutDO> list = payoutBusiness.searchAuditPayout(new GetAuditApplyBO(AuditStatus.REJECT.getCode(),
                TimeUtils.toDate(LocalDate.now().minusDays(1L))));
        if (BeanUtils.isNull(list)) {
            return;
        }
        for (PayoutDO payout : list) {
            logs.info("【用户转账】转账信息:{}", payout);
            Long payoutId = payout.getPayoutId();
            try {
                alibabaPayable.searchPayout(payout.getPayoutCode());
                payoutBusiness.callback(payout);
                logs.info("【用户转账】转账{}处理成功", payoutId);
            } catch (Exception e) {
                logs.error("【用户转账】转账{}处理失败", payoutId, e);
            }
        }
    }
}