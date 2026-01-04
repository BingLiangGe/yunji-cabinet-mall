package com.yunji.order.business;

import com.google.common.collect.Lists;
import com.yunji.base.bo.BelongAmountModifyBO;
import com.yunji.base.bo.StaffAccountModifyBO;
import com.yunji.base.context.BaseCache;
import com.yunji.base.domain.BelongDO;
import com.yunji.base.dto.PayoutFieldDTO;
import com.yunji.base.service.BelongService;
import com.yunji.base.service.StaffService;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.constant.HTTPStatus;
import com.yunji.common.enums.business.TradeMode;
import com.yunji.common.enums.common.CacheCodeExtend;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.domain.SiteDO;
import com.yunji.common.model.domain.StaffDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.DecimalUtils;
import com.yunji.common.utils.StringUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.common.utils.spring.SpringUtils;
import com.yunji.common.utils.uuid.UUIDUtils;
import com.yunji.order.bo.*;
import com.yunji.order.business.remote.AlibabaPayable;
import com.yunji.order.business.remote.PayableHandler;
import com.yunji.order.business.remote.WechatPayable;
import com.yunji.order.domain.PayoutDO;
import com.yunji.order.domain.TradeDO;
import com.yunji.order.dto.PayoutPageDTO;
import com.yunji.order.emuns.PayMode;
import com.yunji.order.emuns.TradeStatus;
import com.yunji.order.emuns.TradeTypes;
import com.yunji.order.service.PayoutService;
import com.yunji.order.service.TradeService;
import com.yunji.order.vo.PayoutVO;
import com.yunji.system.service.TokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

import static com.yunji.order.contstant.UserCode.*;

/**
 * @Package com.yunji.order.business
 * FileName:	PayoutBusiness.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-21 21:28:43
 * Description:
 * 用户提现业务处理
 * Modification History:
 * Author					Date					Version         Description
 * -------------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-04-21 21:28:43     1.0             1.0 Version
 */
@Component
public class PayoutBusiness extends BaseBusiness {
    @Resource
    private TokenService tokenService;

    @Resource
    private BelongService belongService;

    @Resource
    private PayoutService payoutService;

    @Resource
    private StaffService staffService;

    @Resource
    private TradeService tradeService;

    @Value("${wechat.callback.payout:xxx}")
    private String noticeURLPayout;

    private static final String PAYOUT_MESSAGE = "{}用户已提现{}元";

    private static final String NOT_FIND_USER = "未找到用户信息";

    private static final Map<Integer, Class<?>> BUSINESS = new HashMap<>();

    static {
        BUSINESS.put(PayMode.WECHAT.getCode(), WechatPayable.class);
        BUSINESS.put(PayMode.ALIPAY.getCode(), AlibabaPayable.class);
    }

    public List<PayoutDO> searchPayout(PayoutPageDTO payout) {
        List<PayoutDO> payoutDOS = payoutService.searchPayout(payout);
        for (PayoutDO payoutDO : payoutDOS) {
            if (RoleTypes.SITE.getCode().equals(payoutDO.getUserType())) {
                BelongDO belong = BaseCache.getBelong(payoutDO.getBelongId());
                SiteDO site = BaseCache.getSite(belong.getSiteId());
                if (site != null)
                    payoutDO.setCreateName(site.getSiteName() + "-" + site.getSiteContacts());
            }
        }
        return payoutDOS;
    }

    /**
     * @param id 提现ID
     * @return Payout 提现信息
     * @Title selectPayout
     * @Intro 获取提现记录
     * @Date 2024-04-22 01:06:44.234
     */
    public PayoutDO selectPayout(Long id) {
        return payoutService.selectPayout(id);
    }

    /**
     * @param payoutCode 提现流水号
     * @return Payout 提现信息
     * @Title selectPayout
     * @Intro 获取提现记录
     * @Date 2024-04-22 01:06:44.234
     */
    public PayoutDO selectPayout(String payoutCode) {
        return payoutService.selectPayout(payoutCode);
    }

    /**
     * @return Map<String, BigDecimal>
     * @Title getAccountAmount
     * @Desc 获取账户金额
     * @Date 2024-04-22 10:15:26.451
     */
    private Map<String, BigDecimal> getAccountAmount(LoginInfo info) {
        Map<String, BigDecimal> map = new HashMap<>();
        String userType = info.getUserType();
        String userContent = RoleTypes.get(userType);
        logs.info("【账户金额】用户类型={}:{}", userType, userContent);


        if (Objects.equals(RoleTypes.STAFF.getCode(), userType)) {
            Long userId = info.getUserId();
            Assert.isTrue(BeanUtils.isNotNull(userId), "请登录后进行操作!");
            StaffDO staff = staffService.select(info.getUserId());
            Assert.isTrue(BeanUtils.isNotNull(staff), "未找到员工账户信息");
            map.put(EARN_AMOUNT, staff.getEarnAmount());
            map.put(CASH_AMOUNT, staff.getCashAmount());
            map.put(FROZEN_AMOUNT, staff.getFrozenAmount());
            map.put(REMAIN_AMOUNT, staff.getRemainAmount());
            return map;
        }

        if (Objects.equals(RoleTypes.AGENT.getCode(), userType) || Objects.equals(RoleTypes.SITE.getCode(), userType)) {
            Long belongId = info.getBelongId();
            Assert.isTrue(BeanUtils.isNotNull(belongId), "请登录后进行操作!");
            BelongDO belong = belongService.getById(belongId);
            Assert.isTrue(BeanUtils.isNotNull(belong), "未找到账户信息");
            map.put(EARN_AMOUNT, belong.getEarnAmount());
            map.put(CASH_AMOUNT, belong.getCashAmount());
            map.put(FROZEN_AMOUNT, belong.getFrozenAmount());
            map.put(REMAIN_AMOUNT, belong.getRemainAmount());
            return map;
        }
        return map;
    }

    /**
     * @param info   用户信息
     * @param amount 申请金额
     * @return boolean 处理结果
     * @Title frozenAccountAmount
     * @Desc 冻结账户金额
     * @Date 2024-04-23 09:54:06.460
     */
    private boolean frozenAccountAmount(LoginInfo info, BigDecimal amount) {
        String userType = info.getUserType();
        if (Objects.equals(RoleTypes.STAFF.getCode(), userType)) {
            Long userId = info.getUserId();
            logs.info("【冻结员工账户金额】员工账户:{}", userId);
            Assert.isTrue(staffService.updateStaffAccount(StaffAccountModifyBO.builder().id(userId).remainAmount(amount).frozenAmount(amount.negate()).build()), "冻结员工账户金额失败");
            return true;
        }

        if (BeanUtils.equals(userType, RoleTypes.SITE.getCode(), RoleTypes.AGENT.getCode())) {
            Long belongId = info.getBelongId();
            logs.info("【冻结网点/代理账户金额】网点/代理所属ID:{}", belongId);
//            Belong account = new Belong();
//            account.setBelongId(belongId);
//            account.setFrozenAmount(amount);
//            account.setRemainAmount(amount.negate());
            Assert.isTrue(belongService.updateAccount(BelongAmountModifyBO.builder().belongId(belongId)
                    .frozenAmount(amount).remainAmount(amount.negate()).build()), "冻结员工账户金额失败");
            return true;
        }
        return false;
    }

    /**
     * @param vo 提现信息
     * @Title createPayout
     * @Intro 创建提现记录
     * @Date 2024-04-22 01:13:13.687
     */
    public Long createPayout(PayoutVO vo) {
        logs.info("【创建提现】提现信息：{}", vo);
        Integer channel = vo.getChannel();
        String content = PayMode.get(channel);

        LoginInfo info = tokenService.getUser();
        logs.info("【创建提现】登录用户信息：{}", info);
        Assert.isTrue(BeanUtils.isNotNull(info), "请登录后进行操作!");
        Assert.isTrue(BeanUtils.isNotNull(info.getBelongId()), "当前用户缺少信息");

        logs.info("【创建提现】提现渠道={}:{}", channel, content);
        Assert.isTrue((Objects.equals(PayMode.WECHAT.getCode(), channel) || Objects.equals(PayMode.ALIPAY.getCode(), channel)), "未知提现渠道信息!");

        BigDecimal amount = vo.getAmount();
        logs.info("【创建提现】提现金额：{}", amount);
        Assert.isTrue(DecimalUtils.more(amount), "提现金额有误!");

        String account = vo.getAccount();
        String realName = vo.getRealName();
        Assert.isTrue((BeanUtils.isNotNull(account) || BeanUtils.isNotNull(realName)), "账户有误,请再次核对收款账户信息!");

        Map<String, BigDecimal> accountAmount = getAccountAmount(info);
        BigDecimal remainAmount = accountAmount.get(REMAIN_AMOUNT);
        logs.info("【创建提现】账户金额信息:{},剩余金额:{}", accountAmount, remainAmount);
        Assert.isTrue((BeanUtils.isNotNull(accountAmount) && DecimalUtils.more(remainAmount)), "账户余额不足!");

        Assert.isTrue((remainAmount.compareTo(amount) > -1), "提现金额超过账户余额");

        PayoutDO payout = new PayoutDO();
        // 复制上送信息
        BeanUtils.clone(vo, payout);
        // 复制申请人信息
        BeanUtils.clone(info, payout);

        String payoutCode = UUIDUtils.payoutCode();
        payout.setPayoutCode(payoutCode);
        payout.setApplyTime(new Date());
        payout.setRealName(vo.getRealName());
        payout.setUserName(vo.getAccount());
        logs.info("【创建提现】提现信息={}:{}", payoutCode, payout);

        TradeDO trade = new TradeDO();

        BeanUtils.clone(payout, trade);

        String tradeCode = UUIDUtils.tradeCode();
        trade.setTradeCode(tradeCode);
        trade.setOrderCode(payoutCode);
        trade.setPayMode(channel);
        trade.setOpenId(account);
        trade.setTradeType(TradeTypes.PURSE_PAYOUTS.getCode());
        trade.setTradeMode(TradeMode.PAYOUT.getCode());

        trade.setContent(StringUtils.format(PAYOUT_MESSAGE, vo.getRealName(), amount));

        Assert.isTrue(frozenAccountAmount(info, amount), "冻结账户金额失败!");

        Assert.isTrue(payoutService.createPayout(payout), "提现申请失败!");
        trade.setOrderId(payout.getPayoutId());
        Assert.isTrue(tradeService.createTrade(trade), "提现交易失败!");
        return payout.getPayoutId();
    }

    /**
     * @param payout 转账信息
     * @return boolean 解冻结果
     * @Title unfrozenAccountAmount
     * @Desc 解冻账户金额
     * @Date 2024-04-23 10:34:42.558
     */
    private boolean unfrozenAccountAmount(PayoutDO payout) {
        String userType = payout.getUserType();
        String userText = RoleTypes.get(userType);
        BigDecimal amount = payout.getAmount();
        logs.info("【解冻账户金额】用户类型={}:{},解冻金额", userType, userText, amount);

        if (Objects.equals(RoleTypes.STAFF.getCode(), userType)) {
            Long userId = payout.getUserId();
            logs.info("【解冻账户金额】员工账户:{}", userId);
            Assert.isTrue(staffService.updateStaffAccount(StaffAccountModifyBO.builder().id(userId).remainAmount(amount).frozenAmount(amount.negate()).build()), "解冻员工账户金额失败");
            return true;
        }

        if (BeanUtils.equals(userType, RoleTypes.SITE.getCode(), RoleTypes.AGENT.getCode())) {
            Long belongId = payout.getBelongId();
            logs.info("【解冻账户金额】经理用户账户:{}", belongId);
//            Belong account = new Belong();
//            account.setBelongId(belongId);
//            account.setFrozenAmount(amount.negate());
//            account.setRemainAmount(amount);
            Assert.isTrue(belongService.updateAccount(BelongAmountModifyBO.builder().belongId(belongId).frozenAmount(amount.negate())
                    .remainAmount(amount).build()), "解冻经理用户金额失败");
            return true;
        }
        return false;
    }

    /**
     * @param ids 提现ID数组
     * @Title deletePayout
     * @Intro 删除提现记录
     * @Date 2024-04-22 01:06:50.678
     */
    public void deletePayout(Long[] ids) {
        payoutService.deletePayout(ids);
    }

    /**
     * @param payout 提现信息
     * @Title updatePayout
     * @Intro 更新提现记录
     * @Date 2024-04-22 01:06:47.205
     */
    public void updatePayout(PayoutDO payout) {
        payoutService.updatePayout(payout);
    }

    /**
     * @param id 提现ID数组
     * @Title closedPayout
     * @Intro 关闭提现申请
     * @Date 2024-04-22 01:06:50.678
     */
    @Transactional
    public void closedPayout(Long id) {
        PayoutDO payout = payoutService.selectPayout(id);
        logs.info("【取消提现申请】申请提现信息:{}", payout);
        Assert.isTrue(BeanUtils.isNotNull(payout), "未找到转账信息");

        Integer applyStatus = payout.getApplyStatus();
        String applyContent = TradeStatus.get(applyStatus);
        logs.info("【取消提现申请】申请状态={}:{}", payout, applyContent);
        Assert.isTrue(Objects.equals(TradeStatus.APPLYING.getCode(), applyStatus), "申请已受理,无法取消");

        Long payoutId = payout.getPayoutId();
        PayoutDO update = new PayoutDO();
        update.setPayoutId(payoutId);
        update.setClosedTime(new Date());
        Assert.isTrue(payoutService.updatePayout(payout), "记录关闭信息失败");

        Assert.isTrue(payoutService.updatePayout(payoutId, TradeStatus.CLOSED.getCode(), TradeStatus.APPLYING.getCode()), "关闭申请失败");

    }

    /**
     * @param trade 交易信息
     * @Title handlePayout
     * @Desc 处理转账申请
     * @Date 2024-04-23 11:11:46.881
     */
    private boolean handlePayout(TradeDO trade) {
        Integer channel = trade.getPayMode();
        String content = PayMode.get(channel);
        logs.info("【提现审核】处理渠道={}:{}", channel, content);

        boolean result = false;
        try {
            Assert.isTrue(BUSINESS.containsKey(channel), "未知业务处理");
            Class<?> clazz = BUSINESS.get(channel);
            PayableHandler handler = (PayableHandler) SpringUtils.getBean(clazz);

            BigDecimal alipayAmount = trade.getAmount();
            Long wechatAmount = DecimalUtils.multiply(alipayAmount, new BigDecimal(100));
            logs.info("【提现审核】支付宝提现金额{},微信提现金额{}", alipayAmount, wechatAmount);

            String account = trade.getOpenId();
            String payoutCode = trade.getOrderCode();
            String realName = trade.getRealName();
            logs.info("【提现审核】提现账户：{}, 提现姓名:{}, 提现流水号:{}", account, payoutCode, realName);
            // 发起对应支付请求
            PayableBO payable = new PayableBO(account, payoutCode, trade.getContent(), noticeURLPayout, realName, wechatAmount, alipayAmount);
            Map<String, String> map = handler.payoutTrade(payable);
            logs.info("【提现审核】响应结果:{}", map);
            if (BeanUtils.isNotNull(map)) {
                result = true;
            }
        } catch (Exception e) {
            logs.error("【提现审核】转账处理失败", e);
        }
        return result;
    }

    /**
     * @param payoutId 提现ID
     * @param status   审核状态
     * @param reason   拒绝原因
     * @Title auditPayout
     * @Intro 审核提现
     * @Date 2024-04-22 01:06:57.651
     */
    @Transactional
    public Response<String> auditPayout(Long payoutId, Integer status, String reason) {
        PayoutDO payout = null;
        Integer applyStatus = null;
        Integer tradeStatus = null;

        logs.info("【提现审核】提现ID:{}", payoutId);
        payout = payoutService.selectPayout(payoutId);
        logs.info("【提现审核】提现信息:{}", payout);
        Assert.isTrue(BeanUtils.isNotNull(payout), "未找到提现信息");

        String content = TradeStatus.get(status);
        logs.info("【提现审核】审核状态={},{}", status, content);

        applyStatus = payout.getApplyStatus();
        String applyContent = TradeStatus.get(applyStatus);
        logs.info("【提现审核】审核状态={},{}", applyStatus, applyContent);

        Assert.isTrue(Objects.equals(TradeStatus.APPLYING.getCode(), applyStatus), "申请已审核,请勿重复提交");

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(payoutId, TradeTypes.PURSE_PAYOUTS.getCode()));

        Assert.isTrue(BeanUtils.isNotNull(trade), "未找到交易信息");
        logs.info("【提现审核】交易信息：{}", trade);
        tradeStatus = trade.getTradeStatus();
        String tradeContent = TradeStatus.get(tradeStatus);
        logs.info("【提现审核】交易状态={}:{}", tradeStatus, tradeContent);

        LoginInfo info = tokenService.getUser();
        PayoutDO update = new PayoutDO();
        update.setPayoutId(payoutId);
        update.setAuditor(info.getUserId());
        update.setAuditName(info.getNickname());
        update.setAuditRemark(reason);
        update.setAuditTime(new Date());
        Assert.isTrue(payoutService.updatePayout(update), "记录审核信息失败");

        Response<String> r = ResponseHelper.success();

        if (Objects.equals(TradeStatus.REJECTED.getCode(), status)) {
            payoutService.updatePayout(payoutId, TradeStatus.REJECTED.getCode(), applyStatus);
            tradeService.updateTradeStatus(new TradeModifyStatusBO(trade.getTradeId(), TradeStatus.REJECTED.getCode(), Lists.newArrayList(tradeStatus)));
            Assert.isTrue(unfrozenAccountAmount(payout), "解冻账户金额失败");
            logs.info("【提现审核】拒绝申请业务处理");
            r.setCode(HTTPStatus.SUCCESS);
            r.setMsg("审核成功");
            return r;
        }
        boolean result = handlePayout(trade);
        if (result) {
            payoutService.updatePayout(payoutId, TradeStatus.DEPOSIT.getCode(), applyStatus);
            tradeService.updateTradeStatus(new TradeModifyStatusBO(payoutId, TradeStatus.DEPOSIT.getCode(), Lists.newArrayList(tradeStatus)));
            r.setCode(HTTPStatus.SUCCESS);
            r.setMsg("审核成功");
            return r;
        }
        payoutService.updatePayout(payoutId, TradeStatus.FAILURE.getCode(), applyStatus);
        tradeService.updateTradeStatus(new TradeModifyStatusBO(payoutId, TradeStatus.FAILURE.getCode(), Lists.newArrayList(tradeStatus)));

        String subMsg = Boolean.TRUE.equals(redisCache.hasKey(CacheCodeExtend.PARAM_001003.getParam())) ? redisCache.get(CacheCodeExtend.PARAM_001003.getParam()) : "转账失败";

        PayoutDO failUpdate = new PayoutDO();
        failUpdate.setPayoutId(payoutId);
        failUpdate.setAuditRemark(subMsg);
        Assert.isTrue(payoutService.updatePayout(failUpdate), "修改失败");

        unfrozenAccountAmount(payout);
        r.setCode(HTTPStatus.BUSINESS);
        r.setMsg(subMsg);
        return r;
    }

    /**
     * @param payout 转账信息
     * @Title callback
     * @Desc 转账业务回调处理
     * @Date 2024-04-23 14:31:33.478
     */
    @Transactional
    public void callback(PayoutDO payout) {
        Integer applyStatus = payout.getApplyStatus();
        String applyContent = TradeStatus.get(applyStatus);
        logs.info("【转账回调】转账状态={}:{}", applyStatus, applyContent);

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(payout.getPayoutId(), TradeTypes.PURSE_PAYOUTS.getCode()));
        Assert.isTrue(BeanUtils.isNotNull(trade), "未找到交易信息");

        Integer tradeStatus = trade.getTradeStatus();
        String tradeContent = TradeStatus.get(tradeStatus);
        logs.info("【转账回调】交易状态={}:{}", tradeStatus, tradeContent);
        TradeDO updateTrade = new TradeDO();
        updateTrade.setTradeId(trade.getTradeId());
        updateTrade.setPayCode(payout.getPayCode());
        updateTrade.setPayTime(payout.getPayTime());
        tradeService.updateTrade(updateTrade);
        if (Objects.equals(TradeStatus.SUCCESS.getCode(), applyStatus)) {
            return;
        }

        Long belongId = payout.getBelongId();
        String userType = payout.getUserType();
        BigDecimal amount = BeanUtils.getDecimal(payout.getAmount());
        logs.info("【转账回调】提现金额{}", amount);
        BigDecimal accountAmount = BigDecimal.ZERO;

        if (Objects.equals(RoleTypes.AGENT.getCode(), userType) || Objects.equals(RoleTypes.SITE.getCode(), userType)) {
            logs.info("【转账回调】账户:{}", belongId);

            BelongDO belong = belongService.getById(belongId);
            Assert.isTrue(BeanUtils.isNotNull(belong), "未找到账户信息");
            accountAmount = BeanUtils.getDecimal(belong.getRemainAmount());

//            Belong update = new Belong();
//            update.setBelongId(belongId);
//            update.setCashAmount(amount);
//            update.setFrozenAmount(amount.negate());
            Assert.isTrue(belongService.updateAccount(BelongAmountModifyBO.builder().belongId(belongId).cashAmount(amount)
                    .frozenAmount(amount.negate()).build()), "扣减代理账户金额失败");
        }

        payoutService.updatePayout(payout.getPayoutId(), TradeStatus.SUCCESS.getCode(), applyStatus);
        tradeService.updateTradeAmount(new TradeModifyAmountBO(trade.getTradeId(), accountAmount, TradeStatus.SUCCESS.getCode(), Lists.newArrayList(tradeStatus)));
    }

    /**
     * @return List<Payout>
     * @Title searchAuditPayout
     * @Intro 获取失败审核转账列表
     * @Date 2024-05-13 00:03:14.836
     */
    public List<PayoutDO> searchAuditPayout(GetAuditApplyBO bo) {
        return payoutService.searchAuditPayout(bo);
    }

    /**
     * @param payout 转账信息
     * @Title handleParam
     * @Desc 处理参数信息
     * @Date 2024-09-07 11:57:17.257
     */
//    public void handleParam(Payout payout) {
//        LoginInfo user = tokenService.getUser();
//        Assert.isTrue(BeanUtils.isNotNull(user), NOT_FIND_USER);
//        Long belongId = user.getBelongId();
//        String userType = user.getUserType();
//        String userText = RoleTypes.get(userType);
//        logs.info("【转账搜索】当前用户所属ID:{},用户类型={}:{}", belongId, userType, userText);
//        if (BeanUtils.equals(userType, RoleTypes.AGENT.getCode(), RoleTypes.SITE.getCode())) {
//            payout.setBelongId(belongId);
//        }
//    }

    /*-------------------------------------搜索栏---------------------------------------*/

    /**
     * 申请人姓名匹配搜索
     * @param applicantName
     * @return
     */
    /**
     * @param applyName 申请人过滤条件
     * @Title searchApplicantName
     * @Desc 申请人姓名匹配搜索
     * @Date 2024-09-07 11:02:11.778
     * @Return List<String> 匹配结果
     */
    public List<String> searchApplicantName(String applyName) {
        PayoutFieldDTO param = new PayoutFieldDTO();
        param.setCreateName(applyName);
        param.setSearchFiled("p.create_name");
        List<String> list = payoutService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    /**
     * @param applyPhone 申请人手机号
     * @Title searchApplicantPhone
     * @Desc 申请人手机号匹配搜索
     * @Date 2024-09-07 11:07:02.144
     * @Return List<String>
     */
    public List<String> searchApplicantPhone(String applyPhone) {
        PayoutFieldDTO param = new PayoutFieldDTO();
        param.setPhone(applyPhone);
        param.setSearchFiled("p.phone");
        List<String> list = payoutService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }
}
