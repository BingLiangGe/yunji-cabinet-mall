package com.yunji.app.cabinet;

import com.yunji.aggregate.model.vo.container.CabinetStatisticsVO;
import com.yunji.aggregate.service.ContainerAggregateService;
import com.yunji.cabinet.business.CabinetBusiness;
import com.yunji.cabinet.dto.CabinetScanCreateDTO;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.web.cabinet
 * @FileName GateWayCabinetController.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * @Company com
 * @Version 1.0
 * @Since JDK1.8.0_201
 * @CreateTime 2024-06-10 22:42:41
 * @Description 货柜信息
 * @Modification History
 * Author					History Time			Version			Description
 * -------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-10 22:42:41		1.0				1.0
 */
@RestController
@Api(tags = "移动端-货柜信息")
@RequestMapping("/gateway/container")
public class GateWayCabinetController extends BaseController {

    @Resource
    CabinetBusiness cabinetBusiness;

    @Resource
    ContainerAggregateService aggregateService;

    @ApiOperation("员工根据二维码获取货柜信息")
    @GetMapping("/{qrCode}")
    public Response<CabinetStatisticsVO> container(@PathVariable("qrCode") String code) {
        CabinetStatisticsVO cabinet = aggregateService.selectContainerByCode(code);
        return ResponseHelper.success(cabinet);
    }

    @ApiOperation("用户扫码记录添加")
    @PutMapping("/createScanMsg")
    public Response<?> createScanMsg(@RequestBody @Valid CabinetScanCreateDTO dto) {
        return ResponseHelper.handle(cabinetBusiness.createScanMsg(dto), "扫码记录统计失败").withDataId(dto.getScanCode());
    }

    @ApiOperation("用户扫码记录改为离线")
    @PutMapping("/offlineScanMsg/{scanCode}")
    public Response<?> offlineScanMsg(@PathVariable String scanCode) {
        return ResponseHelper.success(cabinetBusiness.offlineScanMsg(scanCode));
    }

    @ApiOperation("员工端删除货柜")
    @DeleteMapping("/{qrCode}")
    @Transactional
    public Response<String> delete(@PathVariable("qrCode") String code) {
        cabinetBusiness.deleteByCode(code);
        return ResponseHelper.success("删除成功");
    }
}