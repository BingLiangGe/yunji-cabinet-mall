package com.yunji.cabinet.business;

import com.yunji.base.context.BaseCache;
import com.yunji.base.domain.BelongDO;
import com.yunji.base.dto.AgentDTO;
import com.yunji.base.enums.StaffNoticeTypes;
import com.yunji.base.service.AgentService;
import com.yunji.base.service.SiteService;
import com.yunji.base.service.StaffNoticeService;
import com.yunji.base.service.StaffService;
import com.yunji.cabinet.bo.*;
import com.yunji.cabinet.consumer.CabinetConsumer;
import com.yunji.cabinet.convert.CabinetConvert;
import com.yunji.cabinet.domain.*;
import com.yunji.cabinet.dto.CabinetDTO;
import com.yunji.cabinet.enums.AccreditStatus;
import com.yunji.cabinet.enums.CellStatus;
import com.yunji.cabinet.enums.MaintainStatus;
import com.yunji.cabinet.enums.MaintainType;
import com.yunji.cabinet.service.ICabinetCellService;
import com.yunji.cabinet.service.ICabinetRecordsService;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.cabinet.service.ICabinetSiteService;
import com.yunji.cabinet.service.impl.FillCargoInfoService;
import com.yunji.cabinet.service.impl.MaintainService;
import com.yunji.cabinet.vo.CabinetCellVO;
import com.yunji.cabinet.vo.CabinetVO;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.HTTPStatus;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.business.StorageType;
import com.yunji.common.enums.common.ErrorEnum;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.exception.ServiceException;
import com.yunji.common.model.domain.SiteDO;
import com.yunji.common.model.domain.StaffDO;
import com.yunji.common.model.domain.StaffNoticeDO;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.ConvertDataUtil;
import com.yunji.common.utils.DecimalUtils;
import com.yunji.common.utils.StringUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.emuns.OpenStatus;
import com.yunji.order.service.OrderService;
import com.yunji.product.bo.ProductAgentSelectQueryBO;
import com.yunji.product.bo.ProductBelongBO;
import com.yunji.product.domain.ProductAgentDO;
import com.yunji.product.domain.ProductDO;
import com.yunji.product.service.IProductAgentService;
import com.yunji.product.service.IProductService;
import com.yunji.storage.bo.StockSelectQueryBO;
import com.yunji.storage.business.StockBusiness;
import com.yunji.storage.business.StorageInteractBusiness;
import com.yunji.storage.domain.StockDO;
import com.yunji.storage.dto.StockDTO;
import com.yunji.storage.dto.StorageOperateDTO;
import com.yunji.storage.enums.StorageBusinessType;
import com.yunji.storage.service.IStockService;
import com.yunji.system.service.ISysNoticeService;
import com.yunji.system.service.TokenService;
import jodd.util.ArraysUtil;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

import static com.yunji.common.constant.CacheCode.*;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.business
 * @FileName CabinetOperateBusiness.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-06-07 10:47:18
 * @Description 货柜操作
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-07 10:47:18		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Component
public class CabinetOperateBusiness extends BaseBusiness {
    @Resource
    AgentService agentService;

    @Resource
    IProductService productService;

    @Resource
    ISysNoticeService noticeService;

    @Resource
    StaffNoticeService staffNoticeService;

    @Resource
    StaffService staffService;

    @Resource
    SiteService siteService;

    @Resource
    ICabinetSiteService cabinetSiteService;

    @Resource
    ICabinetService cabinetService;

    @Resource
    ICabinetCellService cabinetCellService;

    @Resource
    ICabinetSiteService containerSiteService;

    @Resource
    ICabinetRecordsService containerRecordsService;

    @Resource
    StorageInteractBusiness interactBusiness;

    @Resource
    CabinetTemplateBusiness templateBusiness;

    @Resource
    StockBusiness stockBusiness;

    @Resource
    CabinetBusiness cabinetBusiness;

    @Resource
    ICabinetCellService cellService;

    @Resource
    CabinetConsumer cabinetConsumer;

    @Resource
    HardwareInteract interact;

    @Resource
    OrderService orderService;

    @Resource
    MaintainService maintainService;

    @Resource
    FillCargoInfoService fillCargoInfoService;

    @Resource
    IProductAgentService productAgentService;

    @Resource
    IStockService stockService;

    @Resource
    TokenService tokenService;

    private static final String SUPPLY_MESSAGE = "{}号货柜,已补货完成";

    private static final String CLOSED_MESSAGE = "{}号货柜还未关闭,请重新操作";

    private static final String ADD_PRODUCT = "BH8888";

    /**
     * @param qrcode 二维码信息
     * @return CabinetVO 货柜详情
     * @Title selectCabinet
     * @Intro 获取货柜详情
     * @Date 2024-06-10 20:24:09.350
     */
    public CabinetVO selectCabinet(String qrcode) {
        CabinetDO cabinet = handleContainer(qrcode);
        Long cabinetId = cabinet.getContainerId();
        Long belongId = cabinet.getBelongId();
        logs.info("【员工操作】货柜ID:{},货柜所属ID:{}", cabinetId, belongId);

        CabinetVO vo = new CabinetVO();
        BeanUtils.clone(cabinet, vo);

        List<CabinetCellBO> boList = cabinetConsumer.getProductListById(cabinetId, belongId);
        Assert.isTrue(BeanUtils.isNotNull(boList), "当前货柜无商品展示,请联系管理员配置");

        List<CabinetCellVO> voList = CabinetConvert.BOToVO(boList);

        List<CabinetCell> collect = new ArrayList<>();

        voList.forEach(c ->
        {
            if (c.getStatus() == 0) {
                CabinetCell cell = new CabinetCell();
                BeanUtils.clone(c, cell);
                collect.add(cell);
            }
        });

        CabinetSiteDO containerSite = containerSiteService.selectByContainerId(cabinetId);
        if (containerSite != null) {
            SiteDO site = siteService.getById(containerSite.getSiteId());
            vo.setSiteId(site.getId());
            vo.setSiteName(site.getSiteName());
            vo.setRegion(site.getRegion());
            vo.setAddress(site.getAddress());
            vo.setProvinceName(site.getProvinceName());
            vo.setCityName(site.getCityName());
            vo.setCountyName(site.getCountyName());
        }

        vo.setEmptyContainerCells(collect);
        vo.setEmptyContainerNums(collect.size());
        vo.setCells(voList);

        return vo;
    }

    /**
     * @param cabinet 货柜信息
     * @Title bindCabinet
     * @Intro 绑定员工货柜信息
     * @Date 2024-06-11 00:04:52.768
     */
    @Transactional
    public void bindCabinet(CabinetDO cabinet) {
        String qrcode = cabinet.getQrcode();
        logs.info("【货柜绑定】货柜二维码:{}", qrcode);
        Assert.isTrue(BeanUtils.isNotNull(qrcode), "二维码信息不存在");

        LoginInfo user = tokenService.getUser();
        logs.info("【货柜绑定】取出的员工信息{}", user);
        Assert.isTrue(BeanUtils.isNotNull(user), "请先登录");

        Integer typeId = cabinet.getTypeId();
        logs.info("【货柜绑定】货柜类型:{}", typeId);
        Assert.isTrue(BeanUtils.isNotNull(typeId), "货柜类型不能为空");

        Long templateId = cabinet.getTemplateId();
        logs.info("【货柜绑定】模板ID:{}", templateId);
        Assert.isTrue(BeanUtils.isNotNull(templateId), "未找到模板信息");

        String cabinetName = cabinet.getContainerName();
        logs.info("【货柜绑定】货柜名称:{}", cabinetName);
        Assert.isTrue(BeanUtils.isNotNull(cabinetName), "货柜名称为空");
        Assert.isTrue((cabinetName.length() <= 15), "货柜名称过长");

        CabinetBO cabinetBO = cabinetService.select(CabinetSelectQueryBo.builder().qrcode(qrcode).build());
        Assert.isTrue(BeanUtils.isNotNull(cabinetBO), ErrorEnum.BUSINESS_712001.getText());
        CabinetDO origin = cabinetBO.getCabinet();

        Long belongId = user.getBelongId();
        logs.info("【货柜绑定】员工所属:{}", belongId);
        BelongDO belong = BaseCache.getBelong(belongId);
        Assert.isTrue(BeanUtils.isNotNull(belong), "所属信息未找到");

        Long siteId = belong.getSiteId();
        Long agentId = belong.getAgentId();
        logs.info("【货柜绑定】网点ID:{},代理ID:{}", siteId, agentId);
        SiteDO site = siteService.getById(siteId);
        Assert.isTrue(BeanUtils.isNotNull(site), "员工信息未找到");

        AgentDTO agent = agentService.select(agentId);
        Integer limit = agent.getContainerLimit();
        logs.info("【货柜绑定】代理货柜数量限制:{}", limit);

        int count = cabinetService.countCabinet(CabinetCountBO.builder().agentId(agentId).build());
        logs.info("【货柜绑定】当前代理货柜数量:{}", count);
        Assert.isTrue((count < limit), ErrorEnum.BUSINESS_312002.getText());

        Long cabinetId = origin.getContainerId();
        logs.info("【货柜绑定】货柜ID：{}", cabinetId);

        // 处理网点信息 防止重复绑定
        CabinetSiteListQueryBO bo = new CabinetSiteListQueryBO();
        bo.setSiteId(siteId);
        bo.setContainerId(cabinetId);
        List<CabinetSiteDO> cabinetSiteList = cabinetSiteService.search(bo);
        Assert.isTrue(BeanUtils.isNull(cabinetSiteList), "货柜网点已经存在绑定");

        CabinetDO update = new CabinetDO();

        update.setContainerId(cabinetId);
        update.setContainerName(cabinetName);
        update.setChipSn(origin.getChipSn());
        update.setChipImei(origin.getChipImei());

        update.setTypeId(typeId);
        update.setShapeId(origin.getShapeId());
        update.setTemplateId(templateId);

        update.setUseStatus(0);
        update.setUseTime(TimeUtils.getTime());

        update.setManagerId(siteId);
        update.setBelongId(belongId);

        update.setManagerId(siteId);
        update.setManagerName(site.getSiteName());

        update.setStaffId(user.getUserId());
        update.setStaffName(user.getNickname());
        update.setBindTime(TimeUtils.getNowDate());

        update.setAgentId(agentId);
        update.setAgentName(agent.getAgentName());

        // 获取模板信息
        CabinetTemplateBO template = templateBusiness.selectTemplateById(templateId);
        logs.info("【绑定货柜】货柜模板:{}", template);
        Assert.isTrue(BeanUtils.isNotNull(template), "没有该模板");

        // 防止遗留货柜格子
        cellService.deleteByContainerIds(cabinetId);
        List<CabinetTemplateCellDO> cells = template.getCellList();
        cells.forEach(c -> {
            Long productId = c.getProductId();
            Assert.isTrue(BeanUtils.isNotNull(productId), ErrorEnum.BUSINESS_512007.getText());

            ProductAgentDO productAgent = productAgentService.select(ProductAgentSelectQueryBO.builder()
                    .productId(productId).status(LogicCode.NO).belongId(belongId).build());
            Assert.isTrue(BeanUtils.isNotNull(productAgent), ErrorEnum.BUSINESS_512006.getText());

            CabinetCell cell = new CabinetCell();
            cell.setProductId(productId);
            cell.setOrdinal(c.getOrdinal());
            cell.setContainerId(cabinetId);
            cellService.create(cell);
        });

        CabinetSiteDO cabinetSite = new CabinetSiteDO();
        cabinetSite.setSiteId(siteId);
        cabinetSite.setContainerId(cabinetId);
        Assert.isTrue(cabinetSiteService.create(cabinetSite), "修改失败");
        Assert.isTrue(cabinetService.update(update), "修改失败");
    }

    /**
     * @Title currentStaff
     * @Desc 当前员工信息
     * @Date 2024-09-20 14:03:37.395
     * @Return Staff 员工信息
     */
    private StaffDO currentStaff() {
        LoginInfo user = tokenService.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), "未找到用户信息");
        Long userId = user.getUserId();
        StaffDO staff = staffService.select(userId);
        Assert.isTrue(BeanUtils.isNotNull(staff), "未找到员工信息");
        return staff;
    }

    /**
     * @param qrcode   二维码信息
     * @param ordinals 货柜格子信息
     * @Title openedCabinet
     * @Intro 打开货柜格子
     * @Date 2024-06-10 20:33:41.823
     */
    @Transactional
    public void openedCabinet(String qrcode, String ordinals) {
        StaffDO staff = currentStaff();

        logs.info("【员工操作】打开货柜格子:{}", ordinals);
        Assert.isTrue(BeanUtils.isNotNull(ordinals), "格子号不能为空");

        String[] ordinal = ordinals.split(",");
        StringBuilder build = new StringBuilder();
        Integer[] nums = new Integer[ordinal.length];

        for (int i = 0, len = ordinal.length; i < len; i++) {
            Integer num;
            try {
                num = Integer.parseInt(ordinal[i]);
                nums[i] = num;
            } catch (Exception e) {
                logs.error("【测试货柜】数据转换异常", e);
                continue;
            }

            if (build.indexOf(String.valueOf(num)) < 0) {
                build.append(num).append(",");
            }
        }
        ordinals = build.toString();
        logs.info("【员工操作】打开货柜{}门", ordinals);

        CabinetDO cabinet = handleContainer(qrcode);
        Long containerId = cabinet.getContainerId();
        logs.info("【员工操作】打开货柜ID:{}", containerId);

        CabinetCellListQueryBO bo = new CabinetCellListQueryBO();
        bo.setContainerId(containerId);
        bo.setOrdinals(nums);
        List<CabinetCell> cells = cabinetCellService.search(bo);

        // 记录员工开柜日志
        for (CabinetCell cell : cells) {
            insertContainerLogs(staff, cabinet, cell, CellStatus.UNABLE.getCode());
        }
        // 修改占用库存
        lockStock(cabinet, nums);

        String chip = cabinet.getChipImei();
        interact.supplyCabinet(chip, nums);

        // 处理补货信息
        handleOpenFillCargo(cabinet, staff);
    }

    /**
     * @param qrcode 二维码信息
     * @return String 处理结果
     * @Title closedCabinet
     * @Intro 关闭货柜格子
     * @Date 2024-06-10 21:40:47.498
     */
    @Transactional
    public String closedCabinet(String qrcode) {
        CabinetDO cabinet = handleContainer(qrcode);

        Long cabinetId = cabinet.getContainerId();
        logs.info("【员工操作】关闭货柜ID:{}", cabinetId);
        StaffDO staff = currentStaff();
        String closedKey = CONTAINER_LOCK + cabinet.getChipImei();
        if (Boolean.FALSE.equals(redisCache.hasKey(closedKey))) {
            return "关闭成功";
        }
        String openedKey = CONTAINER_UNLOCK + cabinet.getChipImei();

        String openedNums = redisCache.get(openedKey);
        String closedNums = redisCache.get(closedKey);
        logs.info("所有开柜信息{}", closedNums);
        logs.info("剩余关柜信息{}", openedNums);

        if (BeanUtils.isNotNull(openedNums)) {
            String cells = StringUtils.sort(openedNums);
            Assert.isTrue(BeanUtils.isNull(cells), StringUtils.format(CLOSED_MESSAGE, cells.substring(1)));
        }

        redisCache.delete(openedKey);
        redisCache.delete(closedKey);

        logs.info("【员工操作】关闭货柜格子:{}", closedNums);
        String[] cells = closedNums.substring(0, closedNums.length() - 1).split(",");

        // 进行数组转换
        Integer[] nums = Arrays.stream(cells).map(Integer::valueOf).toArray(Integer[]::new);

        CabinetCellListQueryBO bo = new CabinetCellListQueryBO();
        bo.setContainerId(cabinetId);
        bo.setOrdinals(nums);
        List<CabinetCell> list = cabinetCellService.search(bo);

        for (CabinetCell cell : list) {
            // 找到货柜格子信息 如果是关柜状态
            insertContainerLogs(staff, cabinet, cell, CellStatus.ENABLE.getCode());
        }
        sendMessage(cabinet, staff, nums);
        handleStock(cabinet);
        handleCloseFillCargo(cabinet, list);
        Assert.isTrue(cabinetCellService.addProduct(cabinetId, nums), "关闭失败");
        return "关闭成功";
    }

    /**
     * 查看货柜
     */
    public CabinetVO viewContainer(String qrcode) {
        // 获取员工信息
        StaffDO staff = currentStaff();

        CabinetDO cabinet = this.handelQRCode(qrcode);

        logs.info("【查看货柜】货柜信息：{}", cabinet);

        Long staffManagerId = staff.getManagerId();
        Long cabinetManagerId = cabinet.getManagerId();
        logs.info("【查看货柜】员工经理用户ID：{},货柜经理用户ID：{}", staffManagerId, cabinetManagerId);

        Integer accreditStatus = Objects.equals(staffManagerId, cabinetManagerId) ? AccreditStatus.HAVE_ACCREDIT.getCode() : AccreditStatus.NOT_ACCREDIT.getCode();
        logs.info("【查看货柜】网点绑定状态：{}", accreditStatus);
        SiteDO site = BaseCache.getSite(cabinetManagerId);

        CabinetVO vo = new CabinetVO();
        BeanUtils.clone(cabinet, vo);
        vo.setAccreditStatus(accreditStatus);
        vo.setQrCode(cabinet.getQrcode());
        vo.setSiteId(cabinetManagerId);
        vo.setSiteName(BaseCache.getSiteName(cabinetManagerId));
        vo.setAddress(site.getAddress());
        vo.setProvinceName(site.getProvinceName());
        vo.setCityName(site.getCityName());
        vo.setCountyName(site.getCountyName());

        //有权限展示商品信息
        if (Objects.equals(accreditStatus, AccreditStatus.HAVE_ACCREDIT.getCode())) {
            this.fillCabinetVO(vo, cabinet);
        }
        return vo;
    }


    /**
     * 查看货柜详情
     *
     * @param param
     */
    public CabinetVO viewContainerInfo(CabinetDTO param) {
        Long cabinetId = param.getContainerId();
        logs.info("【查看详情】货柜ID:{}", cabinetId);
        CabinetBO bo = cabinetService.select(cabinetId);
        CabinetDO cabinet = bo.getCabinet();
        Assert.isTrue(BeanUtils.isNotNull(cabinet), "未找到货柜信息");

        logs.info("【查看详情】货柜信息:{}", cabinet);
        SiteDO site = BaseCache.getSite(cabinet.getManagerId());

        CabinetVO vo = new CabinetVO();
        BeanUtils.clone(cabinet, vo);
        vo.setSiteName(cabinet.getManagerName());
        vo.setAddress(site.getAddress());
        vo.setProvinceName(site.getProvinceName());
        vo.setCityName(site.getCityName());
        vo.setCountyName(site.getCountyName());
        this.fillCabinetVO(vo, cabinet);
        return vo;
    }

    /**
     * @param update 更新信息
     * @Title update
     * @Desc 员工操作修改货柜
     * @Date 2024-09-02 12:05:57.130
     */
    public void update(CabinetDO update) {
        // 获取员工信息
        StaffDO staff = currentStaff();

        Long cabinetId = update.getContainerId();
        logs.info("【查看货柜】货柜ID:{}", cabinetId);
        CabinetBO bo = cabinetService.select(cabinetId);
        CabinetDO cabinet = bo.getCabinet();
        logs.info("【查看货柜】货柜信息：{}", cabinet);
        Assert.isTrue(BeanUtils.isNotNull(cabinet), "未找到货柜信息");

        Long staffManagerId = staff.getManagerId();
        Long cabinetManagerId = cabinet.getManagerId();
        logs.info("【查看货柜】员工经理用户ID：{},货柜经理用户ID：{}", staffManagerId, cabinetManagerId);

        Assert.isTrue(Objects.equals(staffManagerId, cabinetManagerId), "无权操作");

        cabinetService.update(update);
    }

    /**
     * @param orderId 订单ID
     * @Title againOpenContainer
     * @Desc 用户重新开柜
     * @Date 2024-08-24 15:02:29.997
     */
    public void againOpenContainer(Long orderId) {
        Assert.isTrue(redisCache.hasKey(OPEN_ORDER + orderId), "开柜时效已过");

        // 需要改变格子状态  下发时已经修改状态 不需要再改动
        OrderDO order = orderService.getOrderById(orderId);

        // 拿到开柜次数 在十次内才可以开柜
        Integer openNums = order.getOpenNums();
        logs.info("【重新开柜】订单已开柜次数：{}", openNums);

        String chipImei = order.getChipImei();
        logs.info("【重新开柜】货柜IMEI码：{}", chipImei);
        Integer ordinal = order.getOrdinal();
        logs.info("【重新开柜】货柜格子号：{}", ordinal);
        String qrCode = order.getQrCode();
        logs.info("【重新开柜】货柜二维码：{}", qrCode);

        Assert.isTrue(openNums < 10, "开柜次数已达上线");

        //调操作接口 传 IMEI 和 格子号
        //订单开柜 直接调开柜接口  会不会导致后续 补货异常  订单开柜 记录异常记录
        Assert.isTrue(interact.cabinetStatus(chipImei), ErrorEnum.BUSINESS_712002.getText());
        interact.againCabinet(chipImei, ordinal);
        order.setOpenCabinet(OpenStatus.OPENED.getCode());

        //修改开柜次数
        order.setOpenNums(++openNums);
        Assert.isTrue(orderService.updateOrder(order), "修改失败");

    }

    /**
     * @Title takeOutProduct
     * @Desc 取出全部货柜商品
     * @Date 2024-10-22 19:37:00.139
     */
    @Transactional
    public void takeOutProduct(Long containerId) {
        CabinetBO bo = cabinetService.select(containerId);
        CabinetDO cabinet = bo.getCabinet();
        Assert.isTrue(BeanUtils.isNotNull(cabinet), ErrorEnum.BUSINESS_712001.getText());

        String chip = cabinet.getChipImei();
        logs.info("【取出商品】货柜信息:{}", chip);
        Assert.isTrue(interact.cabinetStatus(chip), ErrorEnum.BUSINESS_712002.getText());

        List<CabinetCell> cells = bo.getCellList();
        Integer[] nums = new Integer[cells.size()];
        List<CabinetCellUpdateBO> updateCells = new ArrayList<>();

        // 先改数据库后发指令  指令无法回滚
        for (CabinetCell cell : cells) {
            Integer ordinal = cell.getOrdinal();
            Integer status = cell.getStatus();

            if (Objects.equals(LogicCode.YES, status)) {
                CabinetCellUpdateBO cellBO = new CabinetCellUpdateBO();
                cellBO.setCellId(cell.getCellId());
                cellBO.setProductId(cell.getProductId());
                cellBO.setStatus(LogicCode.NO);
                updateCells.add(cellBO);
            }

            nums[ordinal - 1] = ordinal;
        }

        // 修改货柜格子状态
        for (CabinetCellUpdateBO updateCell : updateCells) {
            if (BeanUtils.isNotNull(updateCell.getCellId())) {
                cabinetCellService.update(updateCell);
            }
        }

        // 解除占用库存
        unlockStock(cabinet, updateCells);
        // 开柜
        interact.takeOutCabinet(chip, nums);

    }

    @Transactional
    public void takeOutByCell(Long containerId, String ordinals) {
        CabinetBO bo = cabinetService.select(containerId);
        Assert.isTrue(BeanUtils.isNotNull(bo), ErrorEnum.BUSINESS_712001.getText());
        CabinetDO cabinet = bo.getCabinet();

        String chip = cabinet.getChipImei();
        logs.info("【取出商品】货柜芯片信息:{}", chip);
        Assert.isTrue(interact.cabinetStatus(chip), ErrorEnum.BUSINESS_712001.getText());

        List<CabinetCell> cells = bo.getCellList();
        Map<Integer, CabinetCell> cellMap = ConvertDataUtil.list2Map(cells, CabinetCell::getOrdinal);

        String[] ordinal = ordinals.split(",");
        Integer[] nums = new Integer[ordinal.length];
        List<CabinetCellUpdateBO> updateCells = new ArrayList<>();

        for (int i = 0, len = ordinal.length; i < len; i++) {
            Integer num;
            try {
                num = Integer.parseInt(ordinal[i]);
                nums[i] = num;
            } catch (NumberFormatException e) {
                logs.error("【取出商品】数据转换异常", e);
                continue;
            }

            CabinetCell cell = cellMap.get(num);
            if (Objects.equals(LogicCode.YES, cell.getStatus())) {
                CabinetCellUpdateBO cellBO = new CabinetCellUpdateBO();
                cellBO.setCellId(cell.getCellId());
                cellBO.setProductId(cell.getProductId());
                cellBO.setStatus(LogicCode.NO);
                updateCells.add(cellBO);
            }
        }

        // 修改货柜格子状态
        for (CabinetCellUpdateBO updateCell : updateCells) {
            if (BeanUtils.isNotNull(updateCell.getCellId())) {
                cabinetCellService.update(updateCell);
            }
        }

        // 解除占用库存
        unlockStock(cabinet, updateCells);
        // 开柜
        interact.takeOutCabinet(chip, nums);

    }


    /**
     * @param cabinet  货柜信息
     * @param cellList 格子信息
     * @Title handleCloseFillCargo
     * @Desc 处理关柜员工补货
     * @Date 2024-11-01 16:37:40.958
     */
    private void handleCloseFillCargo(CabinetDO cabinet, List<CabinetCell> cellList) {
        MaintainDO select = new MaintainDO();
        select.setContainerId(cabinet.getContainerId());
        select.setMaintainStatus(MaintainStatus.UNCOMPLETED.getCode());
        select.setMaintainType(MaintainType.FILL_CARGO.getCode());
        MaintainDO maintain = maintainService.select(select);
        Assert.isTrue(BeanUtils.isNotNull(maintain), "未找到补货单");

        maintain.setCargoNums(cellList.size());
        maintain.setMaintainStatus(MaintainStatus.COMPLETED.getCode());
        maintain.setEndTime(TimeUtils.getNowDate());
        Assert.isTrue(maintainService.update(maintain), "修改失败");

        List<FillCargoInfoDO> infoList = new ArrayList<>();
        for (CabinetCell cell : cellList) {
            FillCargoInfoDO info = new FillCargoInfoDO();
            BeanUtils.clone(cell, info);
            ProductBelongBO bo = cabinetConsumer.getProductById(cell.getProductId(), cabinet.getBelongId());
            info.setMaintainId(maintain.getMaintainId());
            info.setProductName(bo.getProductName());
            info.setAlbumPics(bo.getAlbumPics());
            info.setPrice(bo.getPrice());
            info.setDiscountPrice(bo.getDiscountPrice());
            infoList.add(info);
        }

        for (FillCargoInfoDO fillCargoInfo : infoList) {
            Assert.isTrue(fillCargoInfoService.create(fillCargoInfo), "新增失败");
        }
    }

    /**
     * @param cabinet
     * @Title handleFillCargo
     * @Desc 处理开柜员工补货
     * @Date 2024-11-01 15:56:44.143
     */
    private void handleOpenFillCargo(CabinetDO cabinet, StaffDO staff) {
        // 先查看是否有补货数据
        MaintainDO select = new MaintainDO();
        select.setContainerId(cabinet.getContainerId());
        select.setMaintainStatus(MaintainStatus.UNCOMPLETED.getCode());
        select.setMaintainType(MaintainType.FILL_CARGO.getCode());
        MaintainDO maintain = maintainService.select(select);
        if (BeanUtils.isNotNull(maintain)) {
            return;
        }

        MaintainDO create = new MaintainDO();
        create.setContainerId(cabinet.getContainerId());
        create.setChipImei(cabinet.getChipImei());
        create.setStaffId(staff.getId());
        create.setStaffName(staff.getStaffName());
        create.setStaffTel(staff.getStaffTel());
        create.setMaintainType(MaintainType.FILL_CARGO.getCode());
        create.setStartTime(TimeUtils.getNowDate());
        Assert.isTrue(maintainService.create(create), "新增失败");

    }

    /**
     * @param qrcode 二维码信息
     * @return Cabinet 货柜信息
     * @Title handleQRCode
     * @Intro 处理二维码信息
     * @Date 2024-06-10 21:56:04.860
     */
    private CabinetDO handleContainer(String qrcode) {
        CabinetDO cabinet = this.handelQRCode(qrcode);
        String chip = cabinet.getChipImei();
        logs.info("【员工操作】货柜芯片信息:{}", chip);
        Assert.isTrue(interact.cabinetStatus(chip), ErrorEnum.BUSINESS_712002.getText());
        StaffDO staff = currentStaff();
        logs.info("【员工操作】员工信息:{}", staff);
        Assert.isTrue(BeanUtils.isNotNull(staff), "请先登录");
        // 判断员工是否能打开对应的货柜
        if (!cabinet.getManagerId().equals(staff.getManagerId())) {
            throw new ServiceException(HTTPStatus.FORBIDDEN, "您没有权限打开此柜子");
        }
        return cabinet;
    }

    /**
     * 处理货柜二维码信息
     *
     * @param qrcode
     * @return+
     */
    public CabinetDO handelQRCode(String qrcode) {
        logs.info("【员工操作】QRCode信息:{}", qrcode);
        //将二维码中的code信息解析出来
//        String code = StringUtils.substringAfterLast(qrcode.replace(" ", ""), "code_");
        logs.info("【员工操作】二维码信息:{}", qrcode);
        Assert.isTrue(BeanUtils.isNotNull(qrcode), "请使用正确的二维码数据");

        CabinetBO bo = cabinetService.select(CabinetSelectQueryBo.builder().qrcode(qrcode).build());
        Assert.isTrue(BeanUtils.isNotNull(bo), ErrorEnum.BUSINESS_712001.getText());
        CabinetDO cabinet = bo.getCabinet();

        // 判断货柜是否已经绑定
        Long agentId = cabinet.getAgentId();
        logs.info("【员工操作】货柜代理信息:{}", agentId);
        if (BeanUtils.isNull(agentId)) {
            throw new ServiceException(HTTPStatus.PAYMENT_REQUIRED, "当前货柜未绑定");
        }
        return cabinet;
    }

    /**
     * 补充货柜信息
     *
     * @param vo
     * @param cabinet
     */
    public void fillCabinetVO(CabinetVO vo, CabinetDO cabinet) {
        Long cabinetId = cabinet.getContainerId();
        Long belongId = cabinet.getBelongId();
        logs.info("【货柜详情】货柜ID:{},所属ID:{}", cabinetId, belongId);
        List<CabinetCellBO> boList = cabinetConsumer.getProductListById(cabinetId, belongId);
        Assert.isTrue(BeanUtils.isNotNull(boList), "当前货柜无商品展示,请联系管理员配置");

        List<CabinetCellVO> voList = CabinetConvert.BOToVO(boList);
        logs.info("【查看货柜】货柜格子信息：{}", voList);

        List<Long> emptyList = new ArrayList<>();
        voList.forEach(cell ->
        {
            if (BeanUtils.equals(CellStatus.UNABLE.getCode(), cell.getStatus())) {
                emptyList.add(cell.getCellId());
            }
        });

        vo.setCells(voList);
        vo.setEmptyContainerNums(emptyList.size());
    }

    /**
     * @param staff   员工信息
     * @param cabinet 货柜信息
     * @param cell    货柜格子
     * @param action  货柜动作
     * @Title insertContainerLogs
     * @Desc 新增货柜操作日志
     * @Date 2024-06-11 09:59:46.611
     */
    public void insertContainerLogs(StaffDO staff, CabinetDO cabinet, CabinetCell cell, Integer action) {
        //找到当前格子的商品信息

        ProductDO product = productService.select(cell.getProductId());
        SiteDO site = cabinetService.getSiteByCid(cabinet.getContainerId());
        Assert.isTrue(BeanUtils.isNotNull(site), "找不到货柜站点信息");

        CabinetRecordsDO containerRecords = new CabinetRecordsDO();
        //货柜信息
        BeanUtils.clone(cabinet, containerRecords);
        //用户信息
        containerRecords.setUserId(staff.getId());
        containerRecords.setUserName(staff.getStaffName());
        containerRecords.setUserType(RoleTypes.STAFF.getCode());
        containerRecords.setManagerId(staff.getManagerId());
        containerRecords.setManagerName(staff.getManagerName());
        containerRecords.setAgentId(staff.getAgentId());
        containerRecords.setAgentName(staff.getAgentName());
        containerRecords.setPhone(staff.getStaffTel());
        //商品信息
        BeanUtils.clone(product, containerRecords);
        containerRecords.setOrdinal(cell.getOrdinal());
        containerRecords.setOrdinalStatus(action);
        containerRecords.setAction(action);
        containerRecords.setOperateType(1);
        //站点信息
        containerRecords.setSiteId(site.getId());
        containerRecords.setSiteName(site.getSiteName());

        containerRecords.setOperateTime(TimeUtils.getNowDate());

        containerRecordsService.create(containerRecords);
    }

    /**
     * @param cabinet 货柜信息
     * @param staff   员工信息
     * @param nums    货柜格子序号
     * @Title sendMessage
     * @Desc 发送货柜操作消息
     * @Date 2024-06-11 10:00:36.488
     */
    public void sendMessage(CabinetDO cabinet, StaffDO staff, Integer... nums) {
        //找到有商品的格子
        List<CabinetCell> cells = cabinetCellService.search(CabinetCellListQueryBO.builder().containerId(cabinet.getContainerId()).build());

        Assert.isTrue(BeanUtils.isNotNull(cells), "找不到货柜商品信息");
        // 将格子序号转为数组
        Integer[] array1 = cells.stream().filter(cell -> cell.getStatus() == 1).map(CabinetCell::getOrdinal).toArray(Integer[]::new);

        //找到货柜所在的站点信息
        CabinetSiteDO containerSite = new CabinetSiteDO();
        containerSite.setContainerId(cabinet.getContainerId());
        SiteDO site = cabinetService.getSiteByCid(cabinet.getContainerId());
        Assert.isTrue(BeanUtils.isNotNull(site), "找不到货柜站点信息");

        //系统补货通知
        SysNoticeDO notice = new SysNoticeDO();

        BeanUtils.copyExcludeBase(cabinet, notice);

        notice.setNoticeTitle("补货成功提醒");
        notice.setNoticeType("1");
        notice.setNoticeContent(StringUtils.format(SUPPLY_MESSAGE, ArraysUtil.toString(nums)));
        notice.setCurrentOrdinal(ArraysUtil.toString(array1));
        //当前有货的格子
        notice.setRegion(site.getRegion());
        notice.setAddress(site.getAddress());
        notice.setStaffId(staff.getId());
        notice.setEmptyCellNums(cabinet.getNums() - array1.length);

        Assert.isTrue((noticeService.insertNotice(notice)), "新增公告成功");

        Long managerId = staff.getManagerId();
        logs.info("【补货通知】货柜管理经理用户:{}", managerId);
        //获取代理员工列表
        List<StaffDO> staffList = staffService.listByManagerId(managerId);
        logs.info("【补货通知】货柜管理经理底下员工信息：{}", staffList);
        List<StaffNoticeDO> staffNotices = new ArrayList<>();

        for (StaffDO param : staffList) {
            StaffNoticeDO staffNotice = new StaffNoticeDO();
            staffNotice.setStaffId(param.getId());
            staffNotice.setNoticeId(notice.getNoticeId());
            staffNotice.setMessageType(StaffNoticeTypes.CAPTURE.getCode());
            staffNotice.setAgentId(cabinet.getAgentId());
            staffNotice.setManagerId(managerId);
            staffNotice.setSiteId(site.getId());
            staffNotice.setUserType(RoleTypes.STAFF.getCode());
            staffNotice.setReadStatus(0);
            staffNotice.setStatus(0);
            staffNotices.add(staffNotice);
        }

        for (StaffNoticeDO staffNotice : staffNotices) {
            Assert.isTrue((staffNoticeService.insertStaffNotice(staffNotice)), "新增员工消息成功");
        }
        //获取员工实时信息
        StaffDO response = staffService.select(staff.getId());

        StaffDO update = new StaffDO();
        update.setId(staff.getId());
        update.setFillCargoCount(response.getFillCargoCount() + 1);
        Assert.isTrue(staffService.update(update), "跟新失败");

    }

    /**
     * @Title handleStock
     * @Desc 员工补货 商品补货入库
     * @Date 2024-09-14 16:05:56.097
     */
    private void handleStock(CabinetDO cabinet) {
        Integer stockStatus = cabinetConsumer.getStockStatus(cabinet.getBelongId());


        if (Objects.equals(LogicCode.YES, stockStatus)) {
            String stockKey = OPERATE_STOCK + cabinet.getChipImei();
            String productIds = redisCache.get(stockKey);

            if (BeanUtils.isNull(productIds)) {
                return;
            }
            String[] ids = productIds.split(",");

            Integer businessType = StorageBusinessType.OPERATE_BUSINESS.getCode();
            logs.info("【补货入库】业务类型:{}", businessType);

            //库存操作参数
            StorageOperateDTO operateDTO = new StorageOperateDTO();
            List<StockDTO> dtoList = new ArrayList<>();

            Long intoBelongId = cabinet.getBelongId();
            logs.info("【补货入库】入库单位:{}", intoBelongId);

            operateDTO.setBelongId(intoBelongId);
            operateDTO.setStorageType(StorageType.INTO_STORAGE.getCode());
            operateDTO.setBusinessType(businessType);
            operateDTO.setBusinessCode(ADD_PRODUCT);

            for (String id : ids) {

                Long productId = Long.parseLong(id);

                StockDTO stockDTO = new StockDTO();
                stockDTO.setProductId(productId);
                stockDTO.setActualQuantity(DecimalUtils.getOne());
                dtoList.add(stockDTO);
            }

            operateDTO.setList(dtoList);
            interactBusiness.operateStorage(operateDTO);

            for (String id : ids) {
                Long productId = Long.parseLong(id);

                StockDO stock = stockService.select(new StockSelectQueryBO(cabinet.getBelongId(), productId));

                BigDecimal warmValue = stock.getWarmValue();
                BigDecimal usableStock = stock.getUsableStock();
                logs.info("【预警消息】预警值:{},可用库存:{}", warmValue, usableStock);

                if (DecimalUtils.more(warmValue, usableStock)) {
                    stockBusiness.sendWarmMessage(stock);
                }
            }
        }

    }

    /**
     * @param cabinet
     * @param nums
     * @Title updateStock
     * @Desc 添加占用库存
     * @Date 2024-09-24 17:13:56.881
     */
    private void lockStock(CabinetDO cabinet, Integer[] nums) {
        Integer stockStatus = cabinetConsumer.getStockStatus(cabinet.getBelongId());
        String chip = cabinet.getChipImei();

        if (Objects.equals(LogicCode.YES, stockStatus)) {
            CabinetCellListQueryBO bo = new CabinetCellListQueryBO();
            bo.setContainerId(cabinet.getContainerId());
            bo.setOrdinals(nums);
            List<CabinetCell> cellList = cabinetCellService.search(bo);
            String stockKey = OPERATE_STOCK + chip;
            StringBuilder productIds = new StringBuilder();

            for (CabinetCell cell : cellList) {
                Integer cellStatus = cell.getStatus();
                Long productId = cell.getProductId();

                // 货柜格子为无货 才会增加库存
                if (Objects.equals(LogicCode.NO, cellStatus)) {
                    String stockProduct = productId + ",";
                    productIds.append(stockProduct);
                }
            }

            logs.info("【员工补货】补货格子:{},补货商品:{}", nums, productIds);
            redisCache.set(stockKey, productIds);

        }
    }

    /**
     * @param cabinet 货柜
     * @Title unlockStock
     * @Desc 解除占用库存
     * @Date 2024-10-23 11:08:23.014
     */
    private void unlockStock(CabinetDO cabinet, List<CabinetCellUpdateBO> cells) {
        Integer stockStatus = cabinetConsumer.getStockStatus(cabinet.getBelongId());
        if (Objects.equals(LogicCode.YES, stockStatus)) {

            List<StockDO> stockList = new ArrayList<>();

            logs.info("【员工补货】货柜Id:{},补货格子:{}", cabinet.getContainerId(), cells);
            for (CabinetCellUpdateBO cell : cells) {
                StockDO stock = new StockDO();
                stock.setBelongId(cabinet.getBelongId());
                stock.setProductId(cell.getProductId());
                stock.setFrozenStock(DecimalUtils.getOne().negate());
                stock.setUsableStock(DecimalUtils.getOne());
                stock.setDisableStock(BigDecimal.ZERO);
                stock.setAllStock(BigDecimal.ZERO);
                stockList.add(stock);
            }

            cabinetConsumer.handleStock(stockList);

        }
    }

    public void unbindCabinet(String qrcode) {
        CabinetBO bo = cabinetService.select(CabinetSelectQueryBo.builder().qrcode(qrcode).build());
        Assert.isTrue(BeanUtils.isNotNull(bo), ErrorEnum.BUSINESS_712001.getText());
        cabinetBusiness.unbindCabinet(bo.getCabinet().getContainerId());
    }
}