package com.yunji.order.business.remote;

import com.yunji.order.bo.PayableBO;
import com.yunji.order.wechat.WechatRefund;
import com.yunji.order.wechat.WechatTrade;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;

public class WechatPayableTest {
    private static final Logger logs = LoggerFactory.getLogger(WechatPayableTest.class);

    @Test
    public void signVerify() {

    }

    @Test
    public void decryptTrade() {

    }

    @Test
    public void createTrade() throws IOException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        String openId = "oK3h25OZt4CgyOwLGuzcahGylmmA";
        String tradeCode = "1000000000003";
        String tradeContent = "测试01";
        String notifyURL = "https://xxx.packifys.com/gateway/wechat/trade/callback";

        PayableBO param = new PayableBO(openId, tradeCode, tradeContent, notifyURL, 1L);
        WechatPayable payable = new WechatPayable();
        WechatTrade trade = payable.createTrade(param);
        logs.info("微信预付款交易信息{}", trade);
    }

    @Test
    public void closeTrade() {

    }

    @Test
    public void tradeRefund() {
        String tradeCode = "1000000000003";
        String tradeContent = "1000000000004";
        String notifyURL = "https://xxx.packifys.com/gateway/wechat/refund/callback";
        PayableBO param = new PayableBO(tradeCode, tradeContent, notifyURL, 1L, 1L);
        WechatPayable payable = new WechatPayable();
        WechatRefund refund = payable.tradeRefund(param);
        logs.info("微信退款交易信息{}", refund);
    }

    @Test
    public void payoutTrade() {

    }

    @Test
    public void testSearchTrade() throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException {
        WechatPayable payable = new WechatPayable();
        payable.searchTrade("");
    }

    @Test
    public void testSearchRefund() throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        WechatPayable payable = new WechatPayable();
        payable.searchRefund("");
    }
}