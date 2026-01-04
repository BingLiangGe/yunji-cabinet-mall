package com.yunji.order.business;

import com.yunji.base.service.MemberService;
import com.yunji.cabinet.bo.CabinetCellBO;
import com.yunji.cabinet.bo.CabinetCellSelectQueryBO;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.enums.CellStatus;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.CabinetCode;
import com.yunji.common.model.domain.MemberDO;
import com.yunji.common.utils.DecimalUtils;
import com.yunji.common.utils.StringUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.order.bo.GetOrderTradeBO;
import com.yunji.order.bo.PayableBO;
import com.yunji.order.business.remote.WechatPayable;
import com.yunji.order.consumer.OrderConsumer;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.domain.TradeDO;
import com.yunji.order.emuns.PayMode;
import com.yunji.order.emuns.TradeStatus;
import com.yunji.order.emuns.TradeTypes;
import com.yunji.order.service.OrderService;
import com.yunji.order.service.TradeService;
import com.yunji.order.wechat.WechatTrade;
import com.yunji.system.context.SystemContext;
import com.yunji.system.service.TokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;


/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.business
 * @Title: TradeBusiness
 * @Description: 支付订单业务处理
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 14:20:20      V1.0        XiaoZhang       新建类
 */
@Component
public class TradeBusiness extends BaseBusiness {
    @Resource
    private TradeService tradeService;

    @Resource
    private TokenService tokenService;

    @Resource
    private OrderService orderService;

    @Resource
    private MemberService memberService;

    @Resource
    private OrderConsumer orderConsumer;

    @Resource
    private WechatPayable wechatPayable;

    @Resource
    private PayableBusiness payableBusiness;

    @Value("${wechat.callback.payable:xxx}")
    private String noticeURLPayable;
    @Value("${wechat.callback.recharge:xxx}")
    private String noticeURLRecharge;

    private static final String MODE_MESSAGE = "支付方式有误";
    private static final String TRADE_MESSAGE = "非法业务操作";
    private static final String TRADE_SUCCESS = "交易已完成";
    private static final String TRADE_FAILURE = "交易拒绝";
    private static final String CELL_MESSAGE = "商品已售罄";
    private static final String NOT_TRADE_MESSAGE = "未找到交易信息";
    private static final String CABINET_MESSAGE = "货柜已离线,请稍后再试!";


    /**
     * @Title purseTrade
     * @Desc 处理钱包购买商品
     * @Date 2024-04-14 15:50:29
     * @Param orderId 订单ID
     */
    public void purseTrade(Long orderId) {
        Assert.isTrue(false, "系统维护中..");

        logs.info("【钱包购买】订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【钱包购买】订单信息:{}", order);

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));
        logs.info("【钱包购买】交易信息:{}", trade);

        Assert.isTrue(BeanUtils.isNotNull(trade), NOT_TRADE_MESSAGE);
        String tradeCode = trade.getTradeCode();
        logs.info("【钱包购买】交易流水号:{}", tradeCode);

        TradeDO updateTrade = new TradeDO();
        updateTrade.setTradeId(trade.getTradeId());

        boolean flag = false;
        String message = MODE_MESSAGE;
        try {
            Integer payMode = trade.getPayMode();
            Integer tradeStatus = trade.getTradeStatus();
            String modeContent = PayMode.get(payMode);
            String tradeContent = TradeStatus.get(tradeStatus);
            logs.info("【钱包购买】交易支付方式{}:{},交易状态{}:{}", payMode, modeContent, tradeStatus, tradeContent);
            Assert.isTrue(Objects.equals(PayMode.PURSE.getCode(), payMode), message);

            message = Objects.equals(TradeStatus.SUCCESS.getCode(), tradeStatus) ? TRADE_SUCCESS : TRADE_FAILURE;
            logs.info("【钱包购买】交易提示消息:{}", message);
            Assert.isTrue((Objects.equals(TradeStatus.APPLYING.getCode(), tradeStatus) || Objects.equals(TradeStatus.FAILURE.getCode(), tradeStatus)), message);

            Integer tradeType = trade.getTradeType();
            String typeContent = TradeTypes.get(tradeType);
            logs.info("【钱包购买】交易类型{}:{}", tradeType, typeContent);

            message = TRADE_MESSAGE;
            Assert.isTrue((TradeTypes.PRODUCT_BUYING.getCode().equals(tradeType)), message);

            message = CABINET_MESSAGE;
            handleCabinet(order.getChipImei());

            BigDecimal tradeAmount = trade.getAmount();
            logs.info("【钱包购买】交易金额{}元", tradeAmount);

            Long memberId = order.getMemberId();
            logs.info("【钱包购买】顾客ID:{}", memberId);
            MemberDO member = memberService.selectMember(memberId);

            message = "未找到顾客信息";
            Assert.isTrue(BeanUtils.isNotNull(member), message);
            BigDecimal remainAmount = member.getRemainAmount();
            BigDecimal actualAmount = order.getActualAmount();
            logs.info("【钱包购买】账户余额:{},支付金额:{}", remainAmount, actualAmount);
            message = "账户余额不足";
            Assert.isTrue(DecimalUtils.more(remainAmount, actualAmount), message);

            logs.info("【钱包购买】开始处理分润、开柜、通知");
            payableBusiness.callback(trade);

            logs.info("【钱包购买】账户余额扣款");

            flag = true;
            updateTrade.setTradeStatus(TradeStatus.SUCCESS.getCode());
        } catch (Exception e) {
            logs.info("【钱包购买】交易处理失败{}", tradeCode, e);

            updateTrade.setTradeStatus(TradeStatus.FAILURE.getCode());
            updateTrade.setMessage(e.getMessage());
            tradeService.updateTrade(updateTrade);
        }
        Assert.isTrue(flag, StringUtils.format("【钱包购买】交易处理失败,失败原因:{}", message));
    }

    /**
     * @Title handleCabinet
     * @Desc 处理货柜信息
     * @Date 2024-04-12 11:52:04
     * @Param imei 芯片IMEI
     */
    private void handleCabinet(String imei) {
        String date = redisCache.get(CabinetCode.CABINET_ALIVE + imei);
        Date dateTime = TimeUtils.parseDate(date);
        Date now = TimeUtils.getNowDate();

        logs.info("【商品购买】{}机柜最后在线时间{},当前时间{}", imei, dateTime, now);

        Assert.isTrue(BeanUtils.isNotNull(now), CABINET_MESSAGE);

        int different = (int) ((now.getTime() - dateTime.getTime()) / 1000);
        // 支付超时 超过10s无法支付
        Assert.isTrue((different < 60), CABINET_MESSAGE);
    }

    /**
     * @return WechatOrder 微信支付信息
     * @Title wechatTrade
     * @Desc 处理微信购买商品
     * @Date 2024-04-12 11:07:24
     * @Param orderId 订单ID
     */
    public WechatTrade wechatTrade(Long orderId) {
        logs.info("【微信购买】订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【微信购买】订单信息:{}", order);

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));
        logs.info("【微信购买】交易信息:{}", trade);

        Assert.isTrue(BeanUtils.isNotNull(trade), NOT_TRADE_MESSAGE);
        String tradeCode = trade.getTradeCode();
        logs.info("【微信购买】交易流水号:{}", tradeCode);

        TradeDO updateTrade = new TradeDO();
        updateTrade.setTradeId(trade.getTradeId());

        Long cabinetId = order.getContainerId();
        Long belongId = order.getBelongId();
        logs.info("【微信购买】货柜ID:{},货柜所属ID:{}", cabinetId, belongId);
        CabinetCellBO bo = orderConsumer.getCabinetCell(CabinetCellSelectQueryBO.builder().cabinetId(cabinetId).ordinal(order.getOrdinal()).build());
        CabinetCell cell = bo.getCell();

        boolean flag = false;
        WechatTrade wechatTrade = null;
        String message = MODE_MESSAGE;
        try {
            Integer payMode = trade.getPayMode();
            String modeContent = PayMode.get(payMode);
            Integer tradeStatus = trade.getTradeStatus();
            String tradeContent = TradeStatus.get(tradeStatus);
            logs.info("【微信购买】交易支付方式{}:{},交易状态{}:{}", payMode, modeContent, tradeStatus, tradeContent);
            Assert.isTrue(Objects.equals(PayMode.WECHAT.getCode(), payMode), MODE_MESSAGE);

            message = Objects.equals(TradeStatus.SUCCESS.getCode(), tradeStatus) ? TRADE_SUCCESS : TRADE_FAILURE;
            logs.info("【微信购买】交易提示消息:{}", message);
            Assert.isTrue((Objects.equals(TradeStatus.APPLYING.getCode(), tradeStatus) || Objects.equals(TradeStatus.FAILURE.getCode(), tradeStatus)), message);

            Integer tradeType = trade.getTradeType();
            String typeContent = TradeTypes.get(tradeType);
            logs.info("【微信购买】交易类型{}:{}", tradeType, typeContent);

            message = TRADE_MESSAGE;
            Assert.isTrue((TradeTypes.PRODUCT_BUYING.getCode().equals(tradeType)), message);

            message = CELL_MESSAGE;
            Integer cellStatus = cell.getStatus();
            logs.info("【微信购买】货柜格子状态:{}", cellStatus);
            Assert.isTrue(CellStatus.ENABLE.getCode().equals(cellStatus), message);

            message = CABINET_MESSAGE;
            handleCabinet(order.getChipImei());

            BigDecimal tradeAmount = trade.getAmount();
            logs.info("【微信购买】交易金额{}元", tradeAmount);

            Long amount = DecimalUtils.multiply(tradeAmount, new BigDecimal("100"));
            logs.info("【微信购买】交易金额{}分", amount);
            String openId = SystemContext.getUser().getOpenId();
            logs.info("【微信购买】用户微信OpenId:{}", openId);

            PayableBO wechat = new PayableBO(openId, tradeCode, trade.getContent(), noticeURLPayable, amount);
            wechatTrade = wechatPayable.createTrade(wechat);
            updateTrade.setResults(wechat.getResult());
            flag = true;
        } catch (Exception e) {
            logs.error("【微信购买】创建微信预付款订单失败{}", tradeCode, e);

            updateTrade.setTradeStatus(TradeStatus.FAILURE.getCode());
            updateTrade.setMessage(e.getMessage());
            tradeService.updateTrade(updateTrade);
        }
        Assert.isTrue(flag, "【微信购买】交易预处理失败,失败原因:" + message);
        return wechatTrade;
    }

    /**
     * @return WechatOrder 微信支付信息
     * @Title wechatRecharge
     * @Desc 处理微信充值支付
     * @Date 2024-04-14 13:52:52
     * @Param orderId 订单ID
     */
    public WechatTrade wechatRecharge(Long orderId) {
        Assert.isTrue(false, "系统维护中..");

        logs.info("【微信充值】订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【微信充值】订单信息:{}", order);


        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));
        logs.info("【微信充值】交易信息:{}", trade);

        Assert.isTrue(BeanUtils.isNotNull(trade), NOT_TRADE_MESSAGE);
        String tradeCode = trade.getTradeCode();
        logs.info("【微信充值】交易流水号:{}", tradeCode);

        TradeDO update = new TradeDO();
        update.setTradeId(trade.getTradeId());

        boolean flag = false;
        WechatTrade wechatTrade = null;
        String message = MODE_MESSAGE;
        try {
            Integer payMode = trade.getPayMode();
            String modeContent = PayMode.get(payMode);

            Integer tradeStatus = trade.getTradeStatus();
            String tradeContent = TradeStatus.get(tradeStatus);
            logs.info("【微信充值】交易支付方式{}:{},交易状态{}:{}", payMode, modeContent, tradeStatus, tradeContent);
            Assert.isTrue(Objects.equals(PayMode.WECHAT.getCode(), payMode), message);

            message = Objects.equals(TradeStatus.SUCCESS.getCode(), tradeStatus) ? TRADE_SUCCESS : TRADE_FAILURE;
            logs.info("【微信充值】交易提示消息:{}", message);
            Assert.isTrue((Objects.equals(TradeStatus.APPLYING.getCode(), tradeStatus)
                    || Objects.equals(TradeStatus.FAILURE.getCode(), tradeStatus)), message);

            Integer tradeType = trade.getTradeType();
            String typeContent = TradeTypes.get(tradeType);
            logs.info("【微信充值】交易类型{}:{}", tradeType, typeContent);
            message = TRADE_MESSAGE;
            Assert.isTrue(TradeTypes.PURSE_RECHARGE.getCode().equals(tradeType), message);

            BigDecimal tradeAmount = trade.getAmount();
            logs.info("【微信充值】交易金额{}元", tradeAmount);

            Long amount = DecimalUtils.multiply(tradeAmount, new BigDecimal("100"));
            logs.info("【微信充值】交易金额{}分", amount);

            String openId = trade.getOpenId();
            logs.info("【微信充值】用户微信OpenId:{}", openId);

            PayableBO wechat = new PayableBO(openId, tradeCode, trade.getContent(), noticeURLRecharge, amount);
            wechatTrade = wechatPayable.createTrade(wechat);
            update.setResults(wechat.getResult());
            flag = true;
        } catch (Exception e) {
            logs.info("【微信充值】创建微信预付款订单失败{}", tradeCode, e);
            update.setMessage(e.getMessage());
            tradeService.updateTrade(update);
        }

        Assert.isTrue(flag, "【微信充值】交易预处理失败,失败原因:" + message);
        return wechatTrade;
    }
}
