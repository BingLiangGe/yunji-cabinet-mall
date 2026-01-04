package com.yunji.cabinet.business;

import com.yunji.cabinet.bo.*;
import com.yunji.cabinet.consumer.CabinetConsumer;
import com.yunji.cabinet.domain.*;
import com.yunji.cabinet.dto.BindCodeDTO;
import com.yunji.cabinet.dto.CabinetBindDTO;
import com.yunji.cabinet.dto.CabinetChipDTO;
import com.yunji.cabinet.dto.CabinetVersionDTO;
import com.yunji.cabinet.enums.CellStatus;
import com.yunji.cabinet.enums.UseStatus;
import com.yunji.cabinet.service.*;
import com.yunji.cabinet.vo.CodeUrlVO;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.common.ErrorEnum;
import com.yunji.common.exception.ServiceException;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.model.params.CabinetUpgrade;
import com.yunji.common.utils.*;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.storage.domain.StockDO;
import com.yunji.storage.service.IStockService;
import com.yunji.system.service.TokenService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

import static com.yunji.common.constant.CabinetCode.CABINET_VERSION;
import static com.yunji.common.constant.CacheCode.CONTAINER_LOCK;
import static com.yunji.common.constant.CacheCode.CONTAINER_UNLOCK;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.business
 * @FileName CabinetChipBusiness.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-06-06 16:03:37
 * @Description 货柜芯片业务处理
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-06 16:03:37		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Component
public class CabinetChipBusiness extends BaseBusiness {
    @Resource
    IBindCodeService bindCodeService;

    @Resource
    IBindCodeLogsService bindCodeLogsService;

    @Resource
    IStockService stockService;

    @Resource
    ICabinetService cabinetService;

    @Resource
    ICabinetCellService cabinetCellService;

    @Resource
    ICabinetShapeService cabinetShapeService;

    @Resource
    HardwareInteract interact;

    @Resource
    IUpgradeFileService cabinetVersionService;

    @Resource
    CabinetConsumer cabinetConsumer;

    @Resource
    TokenService tokenService;

    @Resource
    IUpgradeFileLogService cabinetVersionLogService;

    @Resource
    ICabinetSiteService cabinetSiteService;

    private static final String URL = "https://xxx.packifys.com?code=";

    private static final String SHEET_NAME = "随机二维码地址";

    private static final String NOT_FUND_BIND = "未找到绑定信息!";

    private static final String NOT_FUND_CHIP = "芯片信息不存在!";

    private static final String NOT_FUND_QRCODE = "二维码信息不存在!";

    private static final String NOT_FUND_CABINET = "货柜信息不存在!";

    private static final String NOT_FUND_FILE = "版本文件不存在!";

    private static final String MESSAGE = "{}号货柜还未关闭,请重新操作";


    /**
     * @param nums 指定数量
     * @Title generateQRCode
     * @Desc 生成指定数量二维码地址
     * @Date 2024-06-07 13:52:05.060
     */
    public void generateQRCode(int nums) {
        List<CodeUrlVO> list = new ArrayList<>();
        for (int i = 0; i < nums; i++) {
            //放编码规则
            String uuid = RandomUtils.nextCode();
            CodeUrlVO codeUrlVO = new CodeUrlVO(URL + uuid);
            list.add(codeUrlVO);
        }
        ExcelUtil<CodeUrlVO> util = new ExcelUtil<>(CodeUrlVO.class);
        util.exportExcel(response, list, SHEET_NAME);
    }

    /**
     * @param qrcode 二维码信息
     * @Title unbindQRCode
     * @Desc 解绑二维码信息
     * @Date 2024-06-07 14:41:06.539
     */
    private void unbindQRCode(String qrcode) {
        BindCodeDO bind = bindCodeService.select(BindCodeSelectQueryBO.builder().randomCode(qrcode).build());
        if (BeanUtils.isNull(bind)) {
            return;
        }
        unbindLogs(qrcode, bind.getChipSn());
        BindCodeRemoteBO bo = new BindCodeRemoteBO();
        BeanUtils.clone(bind, bo);
        Assert.isTrue(bindCodeService.delete(bo), "解绑货柜失败");
    }

    /**
     * @param chip 芯片信息
     * @Title unbindChip
     * @Desc 解绑芯片信息
     * @Date 2024-06-07 14:41:34.627
     */
    private void unbindChip(String chip) {
        BindCodeDO bind = bindCodeService.select(BindCodeSelectQueryBO.builder().chipSn(chip).build());
        if (BeanUtils.isNull(bind)) {
            return;
        }
        unbindLogs(bind.getRandomCode(), chip);
        BindCodeRemoteBO bo = new BindCodeRemoteBO();
        BeanUtils.clone(bind, bo);
        Assert.isTrue(bindCodeService.delete(bo), "解绑货柜失败");
    }

    /**
     * @param qrcode 二维码信息
     * @param chip   芯片信息
     * @Title bindLogs
     * @Desc 绑定日志信息
     * @Date 2024-06-07 15:33:05.387
     */
    private void unbindLogs(String qrcode, String chip) {
        BindCodeLogsDO logs = new BindCodeLogsDO();
        logs.setChipSn(chip);
        logs.setRandomCode(qrcode);
        logs.setOperateType(2);
        logs.setDelFlag(0);
        logs.setOperateTime(TimeUtils.getNowDate());
        bindCodeLogsService.create(logs);
    }

    /**
     * @param qrcode 二维码信息
     * @param chip   芯片信息
     * @Title bindLogs
     * @Desc 绑定日志信息
     * @Date 2024-06-07 15:33:05.387
     */
    private void bindLogs(String qrcode, String chip) {
        BindCodeLogsDO logs = new BindCodeLogsDO();
        logs.setChipSn(chip);
        logs.setRandomCode(qrcode);
        logs.setOperateType(1);
        logs.setDelFlag(0);
        logs.setOperateTime(TimeUtils.getNowDate());
        bindCodeLogsService.create(logs);
    }

    /**
     * @param dto 绑定参数
     * @Title bindQRCodeChip
     * @Desc 绑定二维码和芯片
     * @Date 2024-06-07 13:56:12.068
     */
    @Transactional
    public void bindQRCodeChip(BindCodeDTO dto) {
        String code = dto.getRandomCode();
        logs.info("【绑定二维码和芯片信息】二维码信息:{}", code);
        Assert.isTrue(BeanUtils.isNotNull(code), NOT_FUND_QRCODE);

        String imei = dto.getChipImei();
        String sn = dto.getChipSn();
        logs.info("【绑定二维码和芯片信息】芯片IMEI:{},芯片SN:{}", imei, sn);
        Assert.isTrue(BeanUtils.isNotNull(sn), NOT_FUND_CHIP);

        unbindQRCode(code);

        unbindChip(sn);

        //进行绑定
        BindCodeDO bindQrcode = new BindCodeDO();
        bindQrcode.setChipSn(imei);
        bindQrcode.setRandomCode(code);
        bindCodeService.create(bindQrcode);

        bindLogs(code, imei);
    }

    /**
     * @param code 二维码信息
     * @Title unbindQRCodeChip
     * @Desc 解除二维码芯片绑定
     * @Date 2024-06-07 16:17:22.697
     */
    @Transactional
    public void unbindQRCodeChip(String code) {
        logs.info("【解绑二维码和芯片信息】二维码信息:{}", code);
        Assert.isTrue(BeanUtils.isNotNull(code), NOT_FUND_QRCODE);
        BindCodeDO bind = bindCodeService.select(BindCodeSelectQueryBO.builder().randomCode(code).build());
        Assert.isTrue(BeanUtils.isNotNull(bind), NOT_FUND_BIND);

        String chip = bind.getChipSn();
        Assert.isTrue(BeanUtils.isNotNull(chip), NOT_FUND_CHIP);

        CabinetBO cabinetBO = cabinetService.select(CabinetSelectQueryBo.builder().chipImei(chip).build());
        Assert.isTrue(BeanUtils.isNotNull(cabinetBO), NOT_FUND_CABINET);
        CabinetDO cabinet = cabinetBO.getCabinet();

        BindCodeRemoteBO bo = new BindCodeRemoteBO();
        BeanUtils.clone(bind, bo);
        bindCodeService.delete(bo);

        Assert.isTrue(cabinetService.resetCabinetQrcode(cabinet.getContainerId()), "重置二维码失败");

        unbindLogs(code, chip);
    }

    /**
     * @param code 货柜二维码
     * @param nums 打开货柜序号
     * @Title openCells
     * @Intro 打开货柜门
     * @Date 2024-06-08 17:35:53.337
     */
    private void openCells(String code, int[] nums) {
        Assert.isTrue(BeanUtils.isNotNull(code), NOT_FUND_QRCODE);
        BindCodeDO bind = bindCodeService.select(BindCodeSelectQueryBO.builder().randomCode(code).build());
        if (BeanUtils.isNull(bind)) {
            throw new ServiceException(NOT_FUND_BIND);
        }

        String chip = bind.getChipSn();
        logs.info("【测试货柜】芯片信息:{}", chip);
        if (BeanUtils.isNull(chip)) {
            throw new ServiceException(NOT_FUND_CHIP);
        }

        Integer status = bind.getStatus();
        logs.info("【测试货柜】测试状态:{}", status);
        if (status == 1) {
            throw new ServiceException("抱歉 只能测试一次!");
        }
        Assert.isTrue(interact.cabinetStatus(chip), ErrorEnum.BUSINESS_712002.getText());
        interact.testCabinet(chip, nums);
    }

    /**
     * @param dto 测试货柜格子参数
     * @return Integer 货柜格子数量
     * @Title getCabinetCells
     * @Intro 获取货柜格子数量
     * @Date 2024-06-10 18:16:22.089
     */
    private Integer getCabinetCells(CabinetChipDTO dto) {
        Long shapeId = dto.getShapeId();

        Assert.isTrue(BeanUtils.isNotNull(shapeId), "请选择货柜外形");

        CabinetShapeDO shape = cabinetShapeService.select(shapeId);
        Assert.isTrue(BeanUtils.isNotNull(shape), "未找到货柜外形");

        Integer nums = shape.getNums();
        logs.info("【测试货柜】货柜对应格子数量:{}", nums);
        return nums;
    }

    /**
     * @param dto 货柜打开参数
     * @Title openAllCell
     * @Intro 打开货柜所有格子
     * @Date 2024-06-08 16:47:27.129
     */
    public void openAllCell(CabinetChipDTO dto) {
        logs.info("【测试货柜】格子测试货柜格子参数:{}", dto);
        String code = dto.getRandomCode();
        Integer num = getCabinetCells(dto);
        int[] nums = new int[num];
        for (Integer i = 0; i < num; i++) {
            nums[i] = i + 1;
        }
        openCells(code, nums);
    }

    /**
     * @param dto 货柜打开参数
     * @Title openNumCell
     * @Intro 测试打开指定格子
     * @Date 2024-06-08 16:46:42.160
     */
    public void openNumCell(CabinetChipDTO dto) {
        logs.info("【测试货柜】测试货柜格子参数:{}", dto);
        String nums = dto.getNums();
        if (BeanUtils.isNull(nums)) {
            throw new ServiceException("格子号不能为空");
        }

        String qrCode = dto.getRandomCode();
        Integer ordinal = getCabinetCells(dto);

        String[] arr = nums.split(",");
        int[] cells = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            cells[i] = Integer.parseInt(arr[i]);
            boolean validate = cells[i] >= 1 && cells[i] <= ordinal;
            if (!validate) {
                logs.error("CabinetChipBusiness openNumCell param:{} wrong cellNum:{}", JsonUtil.toJsonString(dto), cells[i]);
                throw new ServiceException("非法格子号" + cells[i]);
            }
        }

        logs.info("【测试货柜】打开货柜格子{}", cells);
        if (BeanUtils.isNull(cells)) {
            throw new ServiceException("格子号不能为空");
        }
        openCells(qrCode, cells);
    }

    /**
     * @param dto 货柜信息
     * @return String 处理结果
     * @Title enableCabinet
     * @Intro 启用货柜
     * @Date 2024-06-08 16:46:09.230
     */
    @Transactional
    public String enableCabinet(CabinetBindDTO dto) {
        logs.info("【货柜信息】启用货柜参数:{}", dto);
        String imei = dto.getChipImei();
        String sn = dto.getChipSn();
        Long shapeId = dto.getShapeId();
        String code = dto.getRandomCode();


        // 判断当前二维码是否已经绑定智能柜  绑定了 就将其正式解绑
        CabinetBO bo = cabinetService.select(CabinetSelectQueryBo.builder().qrcode(code).build());
        Assert.isTrue(BeanUtils.isNull(bo), ErrorEnum.BUSINESS_712006.getText());

        CabinetBO bo1 = cabinetService.select(CabinetSelectQueryBo.builder().chipImei(imei).build());
        Assert.isTrue(BeanUtils.isNull(bo1), ErrorEnum.BUSINESS_712006.getText());

        // 根据货柜的平台id  调用接口打开货柜
        String closedKey = CONTAINER_LOCK + imei;
        if (Boolean.FALSE.equals(redisCache.hasKey(closedKey))) {
            return "关闭成功";
        }
        String openedKey = CONTAINER_UNLOCK + imei;

        String openedNums = redisCache.get(openedKey);
        String closedNums = redisCache.get(closedKey);
        logs.info("所有开柜信息{}", closedNums);
        logs.info("剩余关柜信息{}", openedNums);
        // 货柜门未关闭
        if (BeanUtils.isNotNull(openedNums)) {
            String cells = StringUtils.sort(openedNums);
            throw new ServiceException(StringUtils.format(MESSAGE, cells.substring(1)));
        }

        redisCache.delete(openedKey);
        redisCache.delete(closedKey);

        //修改状态为已测试
        BindCodeDO bind = bindCodeService.select(BindCodeSelectQueryBO.builder().randomCode(code).build());
        if (BeanUtils.isNull(bind)) {
            throw new ServiceException(NOT_FUND_BIND);
        }
        bind.setStatus(1);
        bindCodeService.update(bind);

        // 1、如果二维码的不为空 删除掉二维码
        // 2、如果货柜IMEI不为空 删掉IMEI
        // 3、谁不为空 就删谁 再根据IMEI和二维码生成一个新货柜

        //找到货柜类型信息
        CabinetShapeDO containerShape = cabinetShapeService.select(shapeId);
        Assert.isTrue(BeanUtils.isNotNull(containerShape), "未找到货柜类型信息");

        CabinetDO cabinet = new CabinetDO();
        cabinet.setContainerName("柜" + TimeUtils.dateTimeNow());
        cabinet.setShapeId(shapeId);
        cabinet.setShapeName(containerShape.getShapeName());
        cabinet.setNums(containerShape.getNums());
        cabinet.setQrcode(code);
        cabinet.setChipImei(imei);
        cabinet.setChipSn(sn);
        cabinet.setUseStatus(UseStatus.DISUSE.getCode());
        cabinet.setDelFlag(0);
        cabinetService.create(cabinet);
        return "智能柜添加成功";
    }

    /**
     * @param code 二维码信息
     * @return String 芯片信息
     * @Title getChipByRQCode
     * @Intro 根据二维码获取芯片信息
     * @Date 2024-06-08 18:08:28.019
     */
    private String getChipByRQCode(String code) {
        logs.info("【货柜芯片】货柜二维码:{}", code);
        Assert.isTrue(BeanUtils.isNotNull(code), NOT_FUND_QRCODE);
        BindCodeDO bind = bindCodeService.select(BindCodeSelectQueryBO.builder().randomCode(code).build());
        if (BeanUtils.isNull(bind)) {
            throw new ServiceException(NOT_FUND_BIND);
        }
        String chip = bind.getChipSn();
        logs.info("【货柜芯片】芯片信息:{}", chip);
        if (BeanUtils.isNull(chip)) {
            throw new ServiceException(NOT_FUND_CHIP);
        }
        return chip;
    }

    /**
     * @param code 货柜二维码
     * @Title cabinetVersion
     * @Desc 下发查询货柜版本指令
     * @Date 2024-06-07 17:09:02.819
     */
    public void cabinetVersion(String code) {
        String chip = getChipByRQCode(code);
        interact.version(chip);
    }

    /**
     * @param code 货柜二维码
     * @Title currentVersion
     * @Desc 获取货柜当前版本
     * @Date 2024-06-07 17:46:02.981
     * @Return Map<String, String> 版本信息
     */
    public Map<String, String> currentVersion(String code) {
        String chip = getChipByRQCode(code);
        Assert.isTrue(redisCache.hasKey(CABINET_VERSION+chip), "查询失败");
        String version = redisCache.get(CABINET_VERSION+chip);
        Map<String, String> map = new HashMap<>();
        map.put("ver", version);
        return map;
    }

    /**
     * @param code 货柜二维码
     * @Title upgrade
     * @Desc 货柜升级
     * @Date 2024-06-27 10:16:28.400
     */
    public void upgrade(String code, Long fileId) {
        String chip = getChipByRQCode(code);
        UpgradeFileDO file = cabinetVersionService.select(fileId);
        Assert.isTrue(BeanUtils.isNotNull(file), "升级文件信息未找到");
        CabinetUpgrade upgrade = new CabinetUpgrade();
        upgrade.setVersion(file.getVersion());
//        upgrade.setBootFile(file.getFilePath());
        upgrade.setChip(chip);
        interact.upgrade(upgrade);
    }

    /**
     * @param dto 硬件升级信息
     * @Title batchUpgrade
     * @Desc 货柜批量升级
     * @Date 2024-09-06 14:08:55.538
     */
    @Transactional
    public void batchUpgrade(CabinetVersionDTO dto) {
        Long[] containerIds = dto.getContainerIds();
        if (BeanUtils.isNull(containerIds)) {
            return;
        }

        // 获取版本文件信息
        UpgradeFileDO file = cabinetVersionService.select(dto.getFileId());
        Assert.isTrue(BeanUtils.isNotNull(file), NOT_FUND_FILE);
        logs.info("【货柜升级】版本文件信息：{}", file);

        // 获取操作人信息
        LoginInfo user = tokenService.getUser();
        Long userId = user.getUserId();
        String userName = user.getNickname();
        logs.info("【货柜升级】操作人ID：{},姓名:{}", userId, userName);

        List<UpgradeFileLogDO> list = new ArrayList<>();

        for (Long containerId : containerIds) {
            // 获取货柜信息
            CabinetBO bo = cabinetService.select(containerId);
            CabinetDO cabinet = bo.getCabinet();
            Assert.isTrue(BeanUtils.isNotNull(cabinet), NOT_FUND_CABINET);
            logs.info("【货柜升级】货柜信息:{}", cabinet);

            String imei = cabinet.getChipImei();
            CabinetUpgrade upgrade = new CabinetUpgrade();
            upgrade.setVersion(file.getVersion());
//            upgrade.setBootFile(file.getFilePath());
            upgrade.setChip(imei);
            // 发送版本升级请求
            interact.upgrade(upgrade);

            // 记录版本升级日志
            UpgradeFileLogDO log = new UpgradeFileLogDO();
            log.setContainerId(containerId);
            log.setChipImei(cabinet.getChipImei());
            log.setQrcode(cabinet.getQrcode());
            log.setFileId(dto.getFileId());
            log.setFileName(file.getFileName());
            log.setStatus(0);
            log.setOperateId(userId);
            log.setOperateName(userName);
            log.setOperateTime(TimeUtils.getNowDate());
            list.add(log);
        }

        for (UpgradeFileLogDO upgradeFileLog : list) {
            Assert.isTrue(cabinetVersionLogService.create(upgradeFileLog), "新增失败");
        }
    }


    /**
     * @param
     * @Title handleStock
     * @Desc 处理货柜库存
     * @Date 2024-09-25 16:38:40.779
     */
    private void handleStock(Long belongId, List<CabinetCell> cells) {
        if (BeanUtils.isNull(cells)) {
            return;
        }

        List<CabinetCellUpdateBO> updateCells = new ArrayList<>();
        List<StockDO> stockList = new ArrayList<>();
        if (!BeanUtils.isNotNull(belongId)) return;

        Integer stockStatus = cabinetConsumer.getStockStatus(belongId);


        for (CabinetCell cell : cells) {
            if (Objects.equals(CellStatus.UNABLE.getCode(), cell.getStatus())) {
                continue;
            }
            logs.info("【解除商品占用库存】所属ID:{},商品ID:{}", belongId, cell.getProductId());
            StockDO stock = new StockDO();
            if (Objects.equals(LogicCode.YES, stockStatus)) {
                stock.setBelongId(belongId);
                stock.setProductId(cell.getProductId());
                stock.setFrozenStock(DecimalUtils.getOne().negate());
                stock.setUsableStock(DecimalUtils.getOne());
                stock.setAllStock(BigDecimal.ZERO);
                stock.setDisableStock(BigDecimal.ZERO);
                stockList.add(stock);
            }
            if (BeanUtils.isNotNull(cell.getCellId())) {
                CabinetCellUpdateBO update = new CabinetCellUpdateBO();
                update.setCellId(cell.getCellId());
                update.setStatus(CellStatus.UNABLE.getCode());
                updateCells.add(update);
            }
        }

        cabinetConsumer.handleStock(stockList);

        for (CabinetCellUpdateBO updateCell : updateCells) {
            Assert.isTrue(cabinetCellService.update(updateCell), "修改失败");
        }


    }

    /**
     * ------------------------------------------数据加工------------------------------------------
     */

    public CabinetSiteDO updateCabinetSite(Long containerId) {
        CabinetSiteDO cabinetSite = new CabinetSiteDO();
        cabinetSite.setContainerId(containerId);
        return cabinetSite;
    }

    public String viewRssi(String imei) {
        interact.rssi(imei);
        return null;
    }
}