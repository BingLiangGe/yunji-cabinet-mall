package com.yunji.app.cabinet;

import com.yunji.aggregate.model.dto.container.CabinetParam;
import com.yunji.aggregate.model.vo.container.CabinetStatisticsVO;
import com.yunji.aggregate.service.ContainerAggregateService;
import com.yunji.cabinet.business.CabinetOperateBusiness;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.dto.CabinetDTO;
import com.yunji.cabinet.vo.CabinetVO;
import com.yunji.common.annotation.RepeatSubmit;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.cache.LockUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

import static com.yunji.common.constant.LockCacheConstant.CABINET_BIND_LOCK;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.app.user
 * @FileName GateWayScanCodeController.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-04-12 15:30:48
 * @Description 货柜操作交互
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-04-12 15:30:48		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@RestController
@Api(tags = "移动端-货柜操作")
@RequestMapping("/gateway/operate")
public class GateWayOperateController extends BaseController {
    @Resource
    CabinetOperateBusiness business;

    @Resource
    ContainerAggregateService aggregateService;

    @ApiOperation("1.员工端扫码判断是否有权限进行操作")
    @PostMapping("scanCodeAuthentication")
    public Response<CabinetVO> scanCodeAuthentication(@RequestParam("qrcode") String qrcode) {
        CabinetVO vo = business.selectCabinet(qrcode);
        return ResponseHelper.success(vo);
    }

    @ApiOperation("2.员工端扫码绑定货柜")
    @PostMapping("scanCodeBindContainer")
    public Response<String> scanCodeBindContainer(@RequestBody CabinetDO cabinet) {
        boolean getLock = LockUtil.tryLock(CABINET_BIND_LOCK + cabinet.getChipImei(), 50, 50);
        try {
            if (getLock) {
                business.bindCabinet(cabinet);
            }
        }finally {
            LockUtil.unlock(CABINET_BIND_LOCK + cabinet.getChipImei());
        }
        return ResponseHelper.success("绑定成功");
    }

    @ApiOperation("3.员工端扫码之后根据上传的序号打开对应格子")
    @PostMapping("scanCodeOpenContainer")
    @RepeatSubmit
    public Response<Object> scanCodeOpenContainer(@RequestParam("qrcode") String qrcode, @RequestParam("ordinals") String ordinals) {
        business.openedCabinet(qrcode, ordinals);
        return ResponseHelper.success("开柜成功");
    }

    @ApiOperation("4.员工端扫码后关闭货柜接口")
    @PostMapping("scanCodeCloseContainer")
    public Response<String> scanCodeCloseContainer(@RequestParam("qrcode") String qrcode) {
        return ResponseHelper.success(business.closedCabinet(qrcode));
    }

    @ApiOperation("5.员工扫码查看货柜")
    @PostMapping("scanCodeViewContainer")
    public Response<CabinetVO> scanCodeViewContainer(@RequestParam("qrcode") String qrcode) {
        return ResponseHelper.success(business.viewContainer(qrcode));
    }

    @ApiOperation("6.员工查看货柜列表")
    @GetMapping("viewContainerList")
    public Response<List<CabinetStatisticsVO>> viewContainerList(CabinetParam param) {
        List<CabinetStatisticsVO> list = aggregateService.viewContainerList(param);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("7.员工查看货柜详情")
    @PostMapping("viewContainerInfo")
    public Response<CabinetVO> viewContainerInfo(@RequestBody CabinetDTO dto) {
        return ResponseHelper.success(business.viewContainerInfo(dto));
    }

    @ApiOperation("8.员工修改货柜")
    @PostMapping("updateContainer")
    public Response<String> updateContainer(@RequestBody CabinetDO cabinet) {
        business.update(cabinet);
        return ResponseHelper.success("修改成功");
    }

    @ApiOperation("9.交易成功订单重新开柜")
    @PostMapping("againOpenContainer")
    public Response<String> againOpenContainer(@RequestParam("orderId") Long orderId) {
        business.againOpenContainer(orderId);
        return ResponseHelper.success("开柜成功");
    }

    @ApiOperation("10.取出全部商品")
    @PostMapping("takeOutProduct")
    public Response<String> takeOutProduct(@RequestParam("containerId") Long containerId) {
        business.takeOutProduct(containerId);
        return ResponseHelper.success("取出成功");
    }

    @ApiOperation("11.按照格子取出商品")
    @PostMapping("takeOutByCell")
    public Response<String> takeOutByCell(@RequestParam("containerId") Long containerId, @RequestParam("ordinals") String ordinals) {
        business.takeOutByCell(containerId, ordinals);
        return ResponseHelper.success("取出成功");
    }

    @ApiOperation("12.解绑货柜")
    @PostMapping("unbindCabinet")
    @Transactional
    public Response<String> unbindCabinet(@RequestParam("qrcode") String qrcode) {
        business.unbindCabinet(qrcode);
        return ResponseHelper.success();
    }

}