package com.yunji.cabinet.business;

import com.yunji.base.context.BaseCache;
import com.yunji.base.domain.BelongDO;
import com.yunji.base.dto.AgentDTO;
import com.yunji.base.enums.StaffNoticeTypes;
import com.yunji.base.service.StaffNoticeService;
import com.yunji.base.service.StaffService;
import com.yunji.cabinet.bo.*;
import com.yunji.cabinet.consumer.CabinetConsumer;
import com.yunji.cabinet.domain.*;
import com.yunji.cabinet.dto.*;
import com.yunji.cabinet.enums.CabinetScanActionEnums;
import com.yunji.cabinet.enums.CellStatus;
import com.yunji.cabinet.enums.UseStatus;
import com.yunji.cabinet.params.SpecificUpgradeCabinetParam;
import com.yunji.cabinet.service.*;
import com.yunji.cabinet.service.impl.ContainerCycleService;
import com.yunji.cabinet.vo.CabinetCycleVO;
import com.yunji.cabinet.vo.SpecificUpgradeCabinetVO;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.cache.LockUtil;
import com.yunji.common.constant.LockCacheConstant;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.common.ErrorEnum;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.exception.ServiceException;
import com.yunji.common.model.domain.SiteDO;
import com.yunji.common.model.domain.StaffDO;
import com.yunji.common.model.domain.StaffNoticeDO;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.model.dto.ModelBaseDTO;
import com.yunji.common.utils.*;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.product.bo.ProductAgentSelectQueryBO;
import com.yunji.product.bo.ProductBelongBO;
import com.yunji.product.domain.ProductAgentDO;
import com.yunji.product.service.IProductAgentService;
import com.yunji.storage.domain.StockDO;
import com.yunji.storage.dto.StorageFiledDTO;
import com.yunji.system.context.SystemContext;
import com.yunji.system.service.ISysNoticeService;
import jodd.util.ArraysUtil;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Package com.yunji.web.business
 * FileName:	CabinetBusiness.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company: 	云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:	2024-04-08 19:50:14
 * Description:
 * 货柜业务处理
 * Modification History:
 * Author					Date						Version			Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-08 19:50:14			1.0				1.0 Version
 */
@Component
public class CabinetBusiness extends BaseBusiness {

    @Resource
    ICabinetService cabinetService;

    @Resource
    ICabinetSiteService cabinetSiteService;

    @Resource
    ISysNoticeService noticeService;

    @Resource
    StaffNoticeService staffNoticeService;

    @Resource
    StaffService staffService;

    @Resource
    ICabinetCellService cellService;

    @Resource
    ICabinetShapeService shapeService;

    @Resource
    ICabinetTemplateService templateService;

    @Resource
    IProductAgentService productAgentService;

    @Resource
    CabinetConsumer cabinetConsumer;

    @Resource
    private ContainerCycleService containerCycleService;

    private static final String CHANGE_MESSAGE = "{}号货柜,已更换商品";


    public void handleParam(StorageFiledDTO param) {
        LoginInfo user = SystemContext.getUser();
        Long belongId = user.getBelongId();
        String userType = user.getUserType();
        String userText = RoleTypes.get(userType);
        param.setBindSearch(LogicCode.NO);
        logs.info("【货柜参数】当前用户所属ID:{}, 用户类型={}:{}", belongId, userType, userText);
        if (RoleTypes.AGENT.getCode().equals(userType)) {
            param.setParentId(belongId);
        }
        if (RoleTypes.SITE.getCode().equals(userType)) {
            param.setBelongId(belongId);
        }
    }

    /**
     * @Title preHandleCabinet
     * @Desc 预处理货柜信息
     * @Date 2024-04-10 10:22:54
     * @Param container 货柜信息
     */
    private void preHandleCabinet(CabinetDTO cabinet) {
        Integer typeId = cabinet.getTypeId();
        Long shapeId = cabinet.getShapeId();
        String chip = cabinet.getChipImei();
        logs.info("【货柜信息】:芯片序列号{},货柜类型{}", chip, typeId);
        Assert.isTrue((BeanUtils.isNotNull(chip)), "请上送芯片序列号");
        Assert.isTrue((BeanUtils.isNotNull(typeId)), "请上送货柜类型信息");

        // 处理货柜外形信息
        logs.info("【货柜信息】货柜外形ID:{}", shapeId);
        CabinetShapeDO shape = shapeService.select(shapeId);
        Assert.isTrue(BeanUtils.isNotNull(shape), "未找到货柜形状信息");
        cabinet.setShapeName(shape.getShapeName());

        List<CabinetCell> cells = cabinet.getCells();
        Assert.isTrue(BeanUtils.isNotNull(cells), "请添加货柜商品信息");
        int count = cells.size();
        Integer nums = shape.getNums();
        logs.info("【货柜信息】货柜格子数:{},外形数量:{}", count, nums);
        Assert.isTrue(Objects.equals(nums, count), "货柜商品请补充完整");
        cabinet.setNums(nums);

        Long templateId = cabinet.getTemplateId();
        logs.info("【货柜信息】货柜模板信息{}", templateId);
        if (BeanUtils.isNull(templateId)) {
            return;
        }

        CabinetTemplateBO template = templateService.select(templateId);
        Assert.isTrue(BeanUtils.isNotNull(template), "未找到模板信息");
        cabinet.setTemplateName(template.getCabinetTemplate().getTemplateName());
    }

    /**
     * @Title create
     * @Desc 新增货柜
     * @Date 2024-04-08 16:52:16
     * @Param container 货柜信息
     */
    @Transactional
    public Long create(CabinetDTO cabinet) {
        logs.info("【新增货柜】货柜信息【{}】", cabinet);
        // 预处理货柜信息
        preHandleCabinet(cabinet);

        // 获取经理用户信息
        Long siteId = cabinet.getSiteId();
        Long managerId = cabinet.getManagerId();
        logs.info("【新增货柜】网点ID【{}】,网点用户ID:{}", siteId, managerId);
        SiteDO site = BaseCache.getSite(siteId);
        Assert.isTrue(BeanUtils.isNotNull(site), "未找到网点信息");

        Assert.isTrue((BeanUtils.isNotNull(managerId) && BeanUtils.isNotNull(siteId)), "找不到经理用户信息");

        String chipIMEI = cabinet.getChipImei();
        CabinetCheckBO params = new CabinetCheckBO();
        params.setChipImei(chipIMEI);
        // 判断芯片是否被占用
        Assert.isTrue(cabinetService.checkCabinet(params), "货柜芯片已存在");
        // 随机生成qrcode
        cabinet.setQrCode(RandomUtils.nextCode());
        cabinet.setSiteId(siteId);

        CabinetDO create = new CabinetDO();
        BeanUtils.clone(cabinet, create);
        Assert.isTrue(cabinetService.create(create), "添加失败");
        Long containerId = cabinet.getContainerId();
        logs.info("【新增货柜】货柜ID【{}】", containerId);

        // 新增网点信息
        CabinetSiteDO cabinetSite = new CabinetSiteDO();
        cabinetSite.setManagerId(siteId);
        cabinetSite.setSiteId(siteId);
        cabinetSite.setContainerId(containerId);
        Assert.isTrue(cabinetSiteService.create(cabinetSite), "添加失败");

        // 处理货柜格子信息
        List<CabinetCell> cells = cabinet.getCells();
        for (CabinetCell cell : cells) {
            cell.setContainerId(containerId);
            cellService.create(cell);
        }

        return containerId;
    }

    /**
     * @Title update
     * @Desc 修改货柜
     * @Date 2024-04-08 16:55:09
     * @Param cabinet 货柜信息
     */
    @Transactional
    public void update(CabinetDTO cabinet) {
        logs.info("【修改货柜】更新信息{}", cabinet);

        Long cabinetId = cabinet.getContainerId();
        logs.info("【修改货柜】货柜ID:{}", cabinetId);

        CabinetBO bo = cabinetService.select(cabinetId);
        logs.info("【修改货柜】原始信息:{}", bo);
        Assert.isTrue(BeanUtils.isNotNull(bo), "未找到货柜信息");

        // 预处理货柜信息
        preHandleCabinet(cabinet);

        String chipIMEI = cabinet.getChipImei();
        CabinetCheckBO params = new CabinetCheckBO();
        params.setChipImei(chipIMEI);
        params.setContainerId(cabinetId);
        Assert.isTrue(cabinetService.checkCabinet(params), "货柜芯片已存在");

        // 处理网点信息
        CabinetSiteDO site = new CabinetSiteDO();
        site.setSiteId(cabinet.getSiteId());
        site.setContainerId(cabinetId);
        Assert.isTrue(cabinetSiteService.deleteByContainerIds(cabinetId), "修改失败");
        Assert.isTrue(cabinetSiteService.create(site), "创建网点售卖柜关系失败");

        //查询货柜修改前格子信息
        List<CabinetCell> cells = cabinet.getCells();
        logs.info("【修改货柜】现在格子长度【{}】", cells.size());
        // 处理货柜格子信息
        Assert.isTrue(cellService.deleteByContainerIds(cabinetId), "修改失败");

        List<CabinetCell> cellList = new ArrayList<>();
        List<StockDO> stockList = new ArrayList<>();
        List<Integer> ordinals = new ArrayList<>();
        CellProductBO cellProductBO = new CellProductBO();
        cellProductBO.setCabinetBO(bo);
        cellProductBO.setNewCells(cells);
        cellProductBO.setCellList(cellList);
        cellProductBO.setStockList(stockList);
        cellProductBO.setOrdinals(ordinals);
        handleStock(cellProductBO);

        if (!ordinals.isEmpty()) {
            sendMessage(bo.getCabinet(), cellList, ordinals);
        }

        // 跟新库存
        updateStock(stockList, cabinet.getBelongId());

        // 新增格子
        for (CabinetCell cabinetCell : cellList) {
            Assert.isTrue(cellService.create(cabinetCell), "新增失败");
        }

        CabinetDO update = new CabinetDO();
        BeanUtils.clone(cabinet, update);
        Assert.isTrue(cabinetService.update(update), "修改失败");
    }

    /**
     * @Title delete
     * @Desc 删除货柜信息
     * @Date 2024-04-08 18:11:15
     * @Param ids 货柜ID集合
     */
    public void delete(Long... ids) {
        // 删除货柜 解除占用库存
        List<StockDO> stockList = new ArrayList<>();

        for (Long id : ids) {
            CabinetBO bo = cabinetService.select(id);
            List<CabinetCell> cells = bo.getCellList();
            if (BeanUtils.isNull(cells)) {
                continue;
            }

            Long belongId = bo.getCabinet().getBelongId();
            Assert.isTrue(BeanUtils.isNotNull(belongId), ErrorEnum.BUSINESS_121005.getText());

            for (CabinetCell cell : cells) {

                Integer status = cell.getStatus();
                if (Objects.equals(CellStatus.ENABLE.getCode(), status)) {
                    StockDO stock = new StockDO();
                    stock.setUsableStock(DecimalUtils.getOne());
                    stock.setFrozenStock(DecimalUtils.getOne().negate());
                    stock.setBelongId(belongId);
                    stock.setProductId(cell.getProductId());
                    stock.setDisableStock(BigDecimal.ZERO);
                    stock.setAllStock(BigDecimal.ZERO);
                    stockList.add(stock);
                }
            }

            updateStock(stockList, bo.getCabinet().getBelongId());

            AgentDTO agentDTO = cabinetConsumer.selectAgent(bo.getCabinet().getAgentId());
            Assert.isTrue(BeanUtils.isNotNull(agentDTO), "未找到代理信息");
//            cabinetConsumer.deleteUserToken(agentDTO.getBelongId());
//            cabinetConsumer.deleteUserToken(belongId);
//            cabinetConsumer.deleteStaffTokeByBelongId(belongId);

        }

        Assert.isTrue(BeanUtils.isNotNull(ids), "删除失败");
        // 移除货柜商品
        cellService.deleteByContainerIds(ids);
        // 移除货柜站点
        cabinetSiteService.deleteByContainerIds(ids);
        // 删除不解除站点 商品绑定关系
        cabinetService.delete(ids);

        cellService.deleteByContainerIds(ids);

    }


    /**
     * @param dto
     * @Title batchSetProduct
     * @Desc 批量设置商品
     * @Date 2024-09-07 10:37:43.985
     */
    @Transactional
    public void batchSetProduct(SetProductDTO dto) {
        LoginInfo user = SystemContext.getUser();
        Long belongId = user.getBelongId();
        String userType = user.getUserType();

        Long siteId = dto.getSiteId();
        if (Objects.equals(RoleTypes.SITE.getCode(), userType)) {
            BelongDO belong = BaseCache.getBelong(belongId);
            siteId = belong.getSiteId();
        } else {
            Assert.isTrue(BeanUtils.isNotNull(siteId), "请上传站点ID");
        }

        Long[] containerIds = dto.getContainerIds();
        Long templateId = dto.getTemplateId();
        List<CabinetCell> cells = dto.getCells();
        logs.info("【批量设置商品】站点ID:{}", siteId);
        logs.info("【批量设置商品】货柜Ids:{}", containerIds);
        logs.info("【批量设置商品】模板ID：{}", templateId);
        logs.info("【批量设置商品】格子信息:{}", cells);
        Assert.isTrue(BeanUtils.isNotNull(containerIds), "请上传货柜ID");
        Assert.isTrue(BeanUtils.isNotNull(templateId), "请上传模板ID");
        Assert.isTrue(BeanUtils.isNotNull(cells), "请上传商品信息");

        // 检验商品授权
        List<Long> productIds = cells.stream().map(CabinetCell::getProductId).collect(Collectors.toList());
        for (Long productId : productIds) {
            ProductAgentDO select = productAgentService.select(ProductAgentSelectQueryBO.builder().productId(productId)
                    .status(LogicCode.NO).mangerId(siteId).build());
            Assert.isTrue(BeanUtils.isNotNull(select), "缺少商品授权");
        }

        List<CabinetDO> cabinetList = new ArrayList<>();
        List<CabinetCell> newCellList = new ArrayList<>();
        List<StockDO> stockList = new ArrayList<>();

        for (Long containerId : containerIds) {
            List<CabinetCell> cellList = new ArrayList<>();
            CabinetBO bo = cabinetService.select(containerId);

            List<Integer> ordinals = new ArrayList<>();
            CellProductBO cellProductDTO = new CellProductBO();
            cellProductDTO.setCabinetBO(bo);
            cellProductDTO.setNewCells(cells);
            cellProductDTO.setCellList(cellList);
            cellProductDTO.setStockList(stockList);
            cellProductDTO.setOrdinals(ordinals);
            handleStock(cellProductDTO);

            CabinetDO update = new CabinetDO();
            update.setContainerId(containerId);
            update.setTemplateId(templateId);
            cabinetList.add(update);

            if (!ordinals.isEmpty()) {
                sendMessage(bo.getCabinet(), cellList, ordinals);
            }

            // 跟新库存
            newCellList.addAll(cellList);
            updateStock(stockList, bo.getCabinet().getBelongId());
        }


        // 跟新货柜
        for (CabinetDO cabinet : cabinetList) {
            Assert.isTrue(cabinetService.update(cabinet), "修改失败");
        }

        // 删除格子
        Assert.isTrue(cellService.deleteByContainerIds(containerIds), "删除失败");

        // 新增格子
        for (CabinetCell cabinetCell : newCellList) {
            Assert.isTrue(cellService.create(cabinetCell), "新增失败");
        }

    }

    /**
     * @param dto 更改参数
     * @Title handleStock
     * @Desc 处理模板之间商品库存改动信息
     * @Date 2024-09-25 15:06:52.141
     */
    public void handleStock(CellProductBO dto) {
        CabinetDO cabinet = dto.getCabinetBO().getCabinet();
        List<CabinetCell> cells = dto.getNewCells();
        List<CabinetCell> cellList = dto.getCellList();
        Map<Integer, CabinetCell> cellMap = ConvertDataUtil.list2Map(dto.getCabinetBO().getCellList(), CabinetCell::getOrdinal);
        List<StockDO> stockList = dto.getStockList();
        List<Integer> ordinals = dto.getOrdinals();
        Long containerId = cabinet.getContainerId();
        Long belongId = cabinet.getBelongId();

        for (CabinetCell cell : cells) {
            // 同一个商品商品库存不变 非同一个商品 则需要扣减原商品占用库存 提示缺货
            CabinetCell create = new CabinetCell();
            BeanUtils.clone(cell, create);
            create.setContainerId(containerId);
            if (BeanUtils.isNotNull(containerId) && cellMap.size() >= cell.getOrdinal()) {
                CabinetCell ordinalCell = cellMap.get(cell.getOrdinal());
                Integer status = ordinalCell.getStatus();
                if (Objects.equals(CellStatus.ENABLE.getCode(), status) && !Objects.equals(cell.getProductId(), ordinalCell.getProductId())) {
                    StockDO stock = new StockDO();
                    stock.setUsableStock(DecimalUtils.getOne());
                    stock.setFrozenStock(DecimalUtils.getOne().negate());
                    stock.setBelongId(belongId);
                    stock.setProductId(ordinalCell.getProductId());
                    stock.setAllStock(BigDecimal.ZERO);
                    stock.setDisableStock(BigDecimal.ZERO);
                    stockList.add(stock);
                    status = CellStatus.UNABLE.getCode();
                    ordinals.add(cell.getOrdinal());
                }
                create.setStatus(status);
                create.setUnlock(ordinalCell.getUnlock());
            }
            cellList.add(create);
        }
    }

    /**
     * @param list 库存列表
     * @Title updateStock
     * @Desc 修改货柜商品库存
     * @Date 2024-09-25 15:31:25.771
     */
    private void updateStock(List<StockDO> list, Long belongId) {
        Integer stockStatus = cabinetConsumer.getStockStatus(belongId);

        if (Objects.equals(LogicCode.YES, stockStatus)) {
            cabinetConsumer.handleStock(list);
        }
    }

    /**
     * @param cabinet
     * @param ordinals
     * @Title sendMessage
     * @Desc 发送更换商品消息
     * @Date 2024-09-25 15:32:35.867
     */
    private void sendMessage(CabinetDO cabinet, List<CabinetCell> cellList, List<Integer> ordinals) {
        //系统补货通知
        SysNoticeDO notice = new SysNoticeDO();
        Integer[] array1 = cellList.stream().filter(cell -> cell.getStatus() == 1).map(CabinetCell::getOrdinal).toArray(Integer[]::new);

        BeanUtils.copyExcludeBase(cabinet, notice);

        notice.setNoticeTitle("换货提醒");
        notice.setNoticeType("1");
        notice.setNoticeContent(StringUtils.format(CHANGE_MESSAGE, ArraysUtil.toString(new List[]{ordinals})));
        notice.setCurrentOrdinal(ArraysUtil.toString(array1));

        Long belongId = cabinet.getBelongId();
        BelongDO belong = BaseCache.getBelong(belongId);
        logs.info("【换货】货柜所属用户信息:{}", belong);
        Assert.isTrue(BeanUtils.isNotNull(belong), ErrorEnum.BUSINESS_121006.getText());
        Long siteId = belong.getSiteId();
        SiteDO siteInfo = BaseCache.getSite(siteId);

        //当前有货的格子
        notice.setRegion(siteInfo.getRegion());
        notice.setAddress(siteInfo.getAddress());
        notice.setEmptyCellNums(cabinet.getNums() - array1.length);

        Assert.isTrue((noticeService.insertNotice(notice)), "新增公告成功");

        //获取代理员工列表
        List<StaffDO> staffList = staffService.listByManagerId(siteId);
        logs.info("【换货提醒】货柜管理经理底下员工信息：{}", staffList);
        List<StaffNoticeDO> staffNotices = new ArrayList<>();

        for (StaffDO param : staffList) {
            StaffNoticeDO staffNotice = new StaffNoticeDO();
            staffNotice.setStaffId(param.getId());
            staffNotice.setNoticeId(notice.getNoticeId());
            staffNotice.setMessageType(StaffNoticeTypes.CAPTURE.getCode());
            staffNotice.setAgentId(cabinet.getAgentId());
            staffNotice.setManagerId(siteId);
            staffNotice.setSiteId(siteInfo.getId());
            staffNotice.setUserType(RoleTypes.STAFF.getCode());
            staffNotice.setReadStatus(0);
            staffNotice.setStatus(0);
            staffNotices.add(staffNotice);
        }

        for (StaffNoticeDO staffNotice : staffNotices) {
            Assert.isTrue((staffNoticeService.insertStaffNotice(staffNotice)), "新增员工消息成功");
        }
    }

    /**
     * @Title unbindCabinet
     * @Desc 解绑货柜
     * @Date 2024-10-24 13:53:09.868
     */
    public void unbindCabinet(Long containerId) {

        CabinetBO bo = cabinetService.select(containerId);
        CabinetDO cabinet = bo.getCabinet();
        Long belongId = cabinet.getBelongId();
        Assert.isTrue(BeanUtils.isNotNull(belongId), "当前货柜不可进行解绑操作");

        CabinetDO create = new CabinetDO();
        create.setContainerName("柜" + TimeUtils.dateTimeNow());
        create.setShapeId(cabinet.getShapeId());
        create.setShapeName(cabinet.getShapeName());
        create.setNums(cabinet.getNums());
        create.setQrcode(cabinet.getQrcode());
        create.setChipImei(cabinet.getChipImei());
        create.setChipSn(cabinet.getChipSn());
        create.setUseStatus(UseStatus.DISUSE.getCode());
        cabinet.setDelFlag(LogicCode.NO);

        // 货柜库存 未作处理 库存改为单个处理再做处理
        Integer stockStatus = cabinetConsumer.getStockStatus(belongId);
        if (Objects.equals(LogicCode.YES, stockStatus)) {
            List<CabinetCell> cells = bo.getCellList();
            List<StockDO> stockList = new ArrayList<>();
            for (CabinetCell cell : cells) {
                StockDO stock = new StockDO();
                if (Objects.equals(CellStatus.ENABLE.getCode(), cell.getStatus())) {
                    stock.setBelongId(belongId);
                    stock.setProductId(cell.getProductId());
                    stock.setAllStock(BigDecimal.ZERO);
                    stock.setFrozenStock(BigDecimal.ONE.negate());
                    stock.setUsableStock(BigDecimal.ONE);
                    stock.setDisableStock(BigDecimal.ZERO);
                    stockList.add(stock);
                }
            }
            cabinetConsumer.handleStock(stockList);
        }

        // 删除token
        AgentDTO agentDTO = cabinetConsumer.selectAgent(cabinet.getAgentId());
        Assert.isTrue(BeanUtils.isNotNull(agentDTO), "未找到代理信息");
//        cabinetConsumer.deleteUserToken(agentDTO.getBelongId());
//        cabinetConsumer.deleteUserToken(belongId);
//        cabinetConsumer.deleteStaffTokeByBelongId(belongId);

        Assert.isTrue(cabinetService.delete(containerId), "删除失败");

        cellService.deleteByContainerIds(containerId);

        Assert.isTrue(cabinetSiteService.deleteByContainerIds(containerId), "修改失败");

        Assert.isTrue(cabinetService.create(create), "新增失败");

    }

    /*------------------------------------------ 搜索栏 ------------------------------------------*/

    /**
     * @param name 货柜名称
     * @Title searchName
     * @Desc 货柜名称匹配搜索
     * @Date 2024-08-29 14:01:02.250
     * @Return List<String> 名称匹配结果
     */
    public List<String> searchName(String name) {
        Assert.isTrue((name.length() <= 15), "输入的货柜名称不合规");
        StorageFiledDTO param = new StorageFiledDTO();
        param.setContainerName(name);
        param.setSearchFiled("c.container_name");
        handleParam(param);
        List<String> list = cabinetService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : new ArrayList<>();
    }

    /**
     * @param siteName 网点名称
     * @Title searchSiteName
     * @Desc 网点名称匹配
     * @Date 2024-08-29 14:01:39.781
     * @Return List<String> 名称匹配结果
     */
    public List<String> searchSiteName(String siteName) {
        Assert.isTrue((siteName.length() <= 15), "输入的网点名称不合规");
        StorageFiledDTO param = new StorageFiledDTO();
        param.setSiteName(siteName);
        param.setSearchFiled("ts.site_name");
        handleParam(param);
        List<String> list = cabinetService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    /**
     * @param agentName 代理名称
     * @Title searchAgentName
     * @Desc 代理名称匹配
     * @Date 2024-08-29 14:02:12.997
     * @Return List<String> 名称匹配结果
     */
    public List<String> searchAgentName(String agentName) {
        Assert.isTrue((agentName.length() <= 15), "输入的代理商名称不合规");
        StorageFiledDTO param = new StorageFiledDTO();
        param.setAgentName(agentName);
        param.setSearchFiled("au.agent_name");
        handleParam(param);
        List<String> list = cabinetService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<CabinetCycleVO> cyclePageList(CabinetCycleDTO dto) {
        return containerCycleService.cyclePageList(dto);
    }

    public CabinetCellBO convertCellPrice(CabinetCellSelectQueryBO bo) {
        CabinetCell cell = cellService.select(bo);
        Long belongId = cabinetService.getBelongIdByContainerId(cell.getContainerId());
        ProductBelongBO productBelongBO = cabinetConsumer.getProductById(cell.getProductId(), belongId);
        CabinetCellBO cellBO = new CabinetCellBO();
        cellBO.setCell(cell);
        cellBO.setProductBelongBO(productBelongBO);
        return cellBO;
    }

    public boolean createScanMsg(CabinetScanCreateDTO dto) {
        String scanCode = dto.getScanCode();
        String lockCode = LockCacheConstant.CABINET_SCAN_MSG_LOCK + scanCode;
        try {
            boolean b = LockUtil.tryLock(lockCode, 20, 60);
            if (b) {
                ContainerScanDO scanMsg = cabinetService.getScanMsg(scanCode);
                LoginInfo wechatUser = Optional.ofNullable(SystemContext.getUser()).orElseGet(() -> {
                    LoginInfo loginInfo = new LoginInfo();
                    loginInfo.setUserId(-1L);
                    loginInfo.setPhone("-");
                    loginInfo.setNickname("游客");
                    return loginInfo;
                });
                CabinetDO byQrcode = cabinetService.getByQrcode(dto.getQrCode());
                ServiceException.throwException(byQrcode == null, "没有找到货柜" + byQrcode);
                if (scanMsg == null) {
                    scanMsg = new ContainerScanDO(scanCode, wechatUser.getUserId(), wechatUser.getPhone(), wechatUser.getNickname(),
                            byQrcode.getContainerId(), byQrcode.getChipImei(), 0, 0);
                } else {
                    BeanUtils.copyExcludeBase(dto, scanMsg);
                }
                if (CabinetScanActionEnums.ORDER.getCode().equals(dto.getActionType())) {
                    cabinetService.saveScanOrder(new ScanOrderDO(dto.getScanCode(), dto.getOrderId(),
                            byQrcode.getContainerId(), byQrcode.getChipImei()));
                    scanMsg.setOrderTimes(scanMsg.getOrderTimes() + 1);
                    scanMsg.getOrderIds().add(dto.getOrderId());
                } else if (CabinetScanActionEnums.QUERY_PRODUCT.getCode().equals(dto.getActionType())) {
                    cabinetService.saveOrUpdateScanProduct(new ScanProductDO(dto.getScanCode(),
                            dto.getProductId(), 1, byQrcode.getChipImei(), byQrcode.getContainerId()));
                    scanMsg.setQueryProductTimes(scanMsg.getQueryProductTimes() + 1);
                    List<ModelBaseDTO> products = scanMsg.getProducts();
                    boolean match = false;
                    for (ModelBaseDTO product : products) {
                        if (dto.getProductId().equals(product.getId())) {
                            product.setNum(product.getNum() + 1);
                            match = true;
                            break;
                        }
                    }
                    if (!match) products.add(new ModelBaseDTO(dto.getProductId(), 1));
                }else
                    scanMsg.setOnlineStatus(0);
                cabinetService.saveOrUpdateScanMsg(scanMsg);
                dto.setScanCode(scanCode);
            }
        } finally {
            LockUtil.unlock(lockCode);
        }
        return true;
    }

    public boolean offlineScanMsg(String scanCode) {
       return cabinetService.offlineScanMsg(scanCode);
    }

    public List<SpecificUpgradeCabinetVO> specificUpgradeList(SpecificUpgradeCabinetParam param) {
        return cabinetService.specificUpgradeCabinetVOList(param);
    }

    public void deleteByCode(String code) {
        CabinetBO bo = cabinetService.select(CabinetSelectQueryBo.builder().qrcode(code).build());
        delete(bo.getCabinet().getContainerId());
    }

    public void unbindAll(Long siteId) {
        List<Long> containerIds = cabinetService.getContainerIdsBySiteId(siteId);
        for (Long containerId : containerIds) {
            unbindCabinet(containerId);
        }
    }

    @Transactional
    public void batchChange(CabinetChangeDTO dto) {
        List<CabinetBO> list = cabinetService.searchList(new CabinetListQueryBO(dto.getContainerIds(),true));
        // 清除货柜格子数据
        // 清除与网点的关联
        for (CabinetBO bo : list) {
            CabinetDO cabinet = bo.getCabinet();
            List<CabinetCell> cellList = bo.getCellList();
            Long containerId = cabinet.getContainerId();
            // 先清除库存
            CabinetDO createCabinet = new CabinetDO();
            BeanUtils.clone(cabinet, createCabinet);
            createCabinet.setContainerId(null);
            createCabinet.setManagerId(dto.getNewSiteId());
            createCabinet.setManagerName(BaseCache.getSiteName(dto.getNewSiteId()));
            createCabinet.setTemplateId(dto.getTemplateId());
            createCabinet.setBelongId(BaseCache.getBelongBySiteId(dto.getNewSiteId()).getBelongId());
            createCabinet.setStaffId(null);
            createCabinet.setStaffName(null);
            List<StockDO> stockList = new ArrayList<>();
            for (CabinetCell cell : cellList) {
                if (Objects.equals(CellStatus.ENABLE.getCode(), cell.getStatus())) {
                    StockDO stock = new StockDO();
                    stock.setUsableStock(DecimalUtils.getOne());
                    stock.setFrozenStock(DecimalUtils.getOne().negate());
                    stock.setBelongId(cabinet.getBelongId());
                    stock.setProductId(cell.getProductId());
                    stock.setDisableStock(BigDecimal.ZERO);
                    stock.setAllStock(BigDecimal.ZERO);
                    stockList.add(stock);
                }
            }
            if (cabinetService.isRepeatName(cabinet.getContainerName(),containerId))
                createCabinet.setContainerName(createCabinet.getContainerName() + "(重复)");
            updateStock(stockList, createCabinet.getBelongId());
            cabinetService.delete(containerId);
            cellService.deleteByContainerIds(containerId);
            cabinetSiteService.deleteByContainerIds(containerId);
            cabinetService.create(createCabinet);
            cabinetSiteService.create(new CabinetSiteDO(dto.getNewSiteId(),LogicCode.NO,createCabinet.getContainerId()));
            List<CabinetCell> cellCreateList = new ArrayList<>();
            for (CabinetCell cellDO : dto.getCells()) {
                CabinetCell cellCreate = new CabinetCell();
                BeanUtils.clone(cellDO, cellCreate);
                cellCreate.setCellId(null);
                cellCreate.setContainerId(createCabinet.getContainerId());
                cellCreateList.add(cellCreate);
            }
            cellService.batchCreate(cellCreateList);
        }
    }

}



