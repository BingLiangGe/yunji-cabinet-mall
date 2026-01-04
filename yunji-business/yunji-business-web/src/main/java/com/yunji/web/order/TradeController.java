package com.yunji.web.order;

import com.yunji.aggregate.model.dto.analysis.WalletTurnoverParam;
import com.yunji.aggregate.model.dto.order.TradeParam;
import com.yunji.aggregate.model.vo.base.WalletTurnoverVO;
import com.yunji.aggregate.model.vo.order.TradeVO;
import com.yunji.aggregate.service.OrderAggregateService;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.utils.ExcelUtil;
import com.yunji.order.business.TradeBusiness;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.web.order
 * @Title: TradeController
 * @Description: 交易后台信息
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-16 13:43:26      V1.0        XiaoZhang       新建类
 */
@Api(tags = "管理端-交易模块")
@RestController
@RequestMapping("/container/trade/")
public class TradeController extends BaseController {
    @Resource
    private TradeBusiness business;

    @Resource
    private OrderAggregateService aggregate;

    @ApiOperation("交易明细列表")
    @GetMapping("/list")
    public Response<List<TradeVO>> list(@Valid TradeParam params) {
        List<TradeVO> list = aggregate.searchTrade(params);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("交易明细列表导出")
    @PostMapping("/export")
    public void export(TradeParam trade) {
        trade.setExport(true);
        List<TradeVO> list = aggregate.searchTrade(trade);
        ExcelUtil<TradeVO> util = new ExcelUtil<>(TradeVO.class);
        util.hideColumn("updateTime", "updateName", "remarks", "createBy",
                "createName", "updateBy", "createTime");
        util.exportExcel(response, list, "交易明细");
    }

    @ApiOperation("钱包流水")
    @GetMapping("/walletTurnoverList")
    public Response<List<WalletTurnoverVO>> walletTurnoverList(WalletTurnoverParam param) {
        return ResponseHelper.successWithPage(aggregate.walletTurnoverList(param));
    }

    @ApiOperation("钱包流水导出")
    @PostMapping("/walletTurnoverExport")
    public void walletTurnoverExport(WalletTurnoverParam param) {
        List<WalletTurnoverVO> list = aggregate.walletTurnoverList(param);
        ExcelUtil<WalletTurnoverVO> util = new ExcelUtil<>(WalletTurnoverVO.class);
        util.exportExcel(response, list, "钱包流水导出");
    }

    /**
     * ------------------------------------------ 搜索栏 ------------------------------------------
     */

    @ApiOperation("账户名称匹配搜索")
    @GetMapping("/searchUserName")
    public Response<List<String>> searchUserName(@RequestParam("userName") String userName) {
        Assert.isTrue(userName.length() <= 15, "输入的账号名称不合规");
        List<String> list = aggregate.searchUserName(userName);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("货柜名称匹配搜索")
    @GetMapping("/searchContainerName")
    public Response<List<String>> searchContainerName(@RequestParam("containerName") String containerName) {
        Assert.isTrue(containerName.length() <= 15, "输入的货柜名称不合规");
        List<String> list = aggregate.searchContainerName(containerName);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("商品名称匹配搜索")
    @GetMapping("/searchProductName")
    public Response<List<String>> searchProductName(@RequestParam("productName") String productName) {
        Assert.isTrue(productName.length() <= 30, "输入的商品名称不合规");
        List<String> list = aggregate.searchProductName(productName);
        return ResponseHelper.successWithPage(list);
    }
}
