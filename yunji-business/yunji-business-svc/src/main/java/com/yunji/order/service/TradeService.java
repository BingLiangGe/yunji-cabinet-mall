package com.yunji.order.service;

import cn.hutool.core.collection.CollUtil;
import com.google.common.collect.Lists;
import com.yunji.order.bo.GetOrderTradeBO;
import com.yunji.order.bo.TradeModifyAmountBO;
import com.yunji.order.bo.TradeModifyStatusBO;
import com.yunji.order.dao.ITradeDao;
import com.yunji.order.domain.TradeDO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.service.impl
 * @Title: TradeServiceImpl
 * @Description: 支付订单接口实现
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 14:19:02      V1.0        XiaoZhang       新建类
 */

@Service
public class TradeService {
    @Resource
    private ITradeDao tradeDao;

    public TradeDO selectTrade(String tradeCode) {
        return tradeDao.getByTradeCode(tradeCode);
    }

    public boolean createTrade(TradeDO trade) {
        return tradeDao.save(trade);
    }


    public boolean updateTrade(TradeDO trade) {
        return tradeDao.updateById(trade);
    }

    public boolean updateTradeStatus(TradeModifyStatusBO bo) {
        return tradeDao.updateTrade(bo);
    }

    public boolean updateTradeAmount(TradeModifyAmountBO bo) {
        return tradeDao.updateTrade(bo);
    }

    public List<TradeDO> listByOrderIds(List<Long> orderIds, Integer payType) {
        List<List<Long>> splitList = CollUtil.split(orderIds, 500);
        List<TradeDO> tradeList = Lists.newArrayList();
        for (List<Long> ids : splitList) {
            List<TradeDO> l = tradeDao.listByOrderIds(ids, payType);
            tradeList.addAll(l);
        }
        return tradeList;
    }

    public boolean existsTrade(GetOrderTradeBO getOrderTradeBO) {
        return tradeDao.existsTrade((getOrderTradeBO));
    }

    public TradeDO getTrade(GetOrderTradeBO bo) {
        return tradeDao.getTrade(bo);
    }
}
