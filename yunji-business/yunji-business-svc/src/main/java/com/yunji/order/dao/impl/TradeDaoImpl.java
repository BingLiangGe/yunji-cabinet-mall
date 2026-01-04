package com.yunji.order.dao.impl;

import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.order.bo.GetOrderTradeBO;
import com.yunji.order.bo.TradeModifyAmountBO;
import com.yunji.order.bo.TradeModifyStatusBO;
import com.yunji.order.dao.ITradeDao;
import com.yunji.order.domain.TradeDO;
import com.yunji.order.mapper.ITradeMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2024/12/16 15:29
 * @description : TODO
 **/
@Repository
public class TradeDaoImpl extends BaseDaoImpl<ITradeMapper, TradeDO> implements ITradeDao {

    @Override
    public List<TradeDO> listByOrderIds(List<Long> ids, Integer payType) {
        return lambdaQuery().in(TradeDO::getOrderId, ids).eq(payType != null, TradeDO::getPayType, payType).list();
    }

    @Override
    public TradeDO getTrade(GetOrderTradeBO bo) {
        return lambdaQuery().eq(TradeDO::getOrderId, bo.getOrderId()).eq(TradeDO::getTradeType, bo.getTradeType()).one();
    }

    @Override
    public boolean existsTrade(GetOrderTradeBO bo) {
        return lambdaQuery().eq(TradeDO::getOrderId, bo.getOrderId()).eq(TradeDO::getTradeType, bo.getTradeType()).exists();
    }

    @Override
    public TradeDO getByTradeCode(String tradeCode) {
        return lambdaQuery().eq(TradeDO::getTradeCode, tradeCode).one();
    }

    @Override
    public boolean updateTrade(TradeModifyStatusBO bo) {
        LambdaUpdateChainWrapper<TradeDO> update = lambdaUpdate();
        if (bo instanceof TradeModifyAmountBO) {
            TradeModifyAmountBO amtBo = (TradeModifyAmountBO) bo;
            update.set(amtBo.getAccountAmt() != null, TradeDO::getAccountAmount, amtBo.getAccountAmt());
        }
        return modifyStatusById(update, bo, TradeDO::getTradeId, TradeDO::getTradeStatus);
    }
}
