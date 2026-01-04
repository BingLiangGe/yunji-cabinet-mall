package com.yunji.app.cabinet;

import com.yunji.cabinet.business.CabinetChipBusiness;
import com.yunji.cabinet.dto.BindCodeDTO;
import com.yunji.cabinet.dto.CabinetBindDTO;
import com.yunji.cabinet.dto.CabinetChipDTO;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @Package com.yunji.web.cabinet
 * FileName:	GateWayChipTestController.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-03-30 09:31:06
 * Description:
 * 移动端-工厂测试交互
 * Modification History:
 * Author					Date						Version			Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-03-30 09:31:06			1.0				1.0 Version
 */
@RestController
@Api(tags = "移动端-工厂测试")
@RequestMapping("/gateway/chip")
public class GateWayChipTestController extends BaseController {
    @Resource
    private CabinetChipBusiness cabinetChipBusiness;

    @GetMapping("randomUrl")
    @ApiOperation("导出随机生成二维码链接")
    public void generateQRCode(@RequestParam("number") int nums) {
        cabinetChipBusiness.generateQRCode(nums);
    }

    @PostMapping("/bindCode")
    @ApiOperation("绑定二维码和芯片信息")
    public Response<String> bindQRCodeChip(@RequestBody BindCodeDTO dto) {
        cabinetChipBusiness.bindQRCodeChip(dto);
        return ResponseHelper.success("绑定成功");
    }

    @PostMapping("/untieBind")
    @ApiOperation("解绑二维码和芯片信息")
    public Response<String> unbindQRCodeChip(@RequestParam(value = "randomCode") String code) {
        cabinetChipBusiness.unbindQRCodeChip(code);
        return ResponseHelper.success("解绑成功");
    }

    //测试打开全部柜门
    @ApiOperation("测试打开全部柜门")
    @PostMapping("/checkBind")
    public Response<String> checkBind(@RequestBody CabinetChipDTO dto) {
        cabinetChipBusiness.openAllCell(dto);
        return ResponseHelper.success();
    }

    //测试按照格子号打开柜门
    @ApiOperation("测试按照格子号打开柜门")
    @PostMapping("/checkBindNums")
    public Response<String> checkBindNums(@RequestBody CabinetChipDTO dto) {
        cabinetChipBusiness.openNumCell(dto);
        return ResponseHelper.success();
    }

    @Transactional
    @ApiOperation("确认成功并激活货柜")
    @PostMapping("/confirmBind")
    public Response<String> enableCabinet(@RequestBody CabinetBindDTO dto) {
        return ResponseHelper.success(cabinetChipBusiness.enableCabinet(dto));
    }

    @ApiOperation("存入版本号")
    @PostMapping("/saveVersion")
    public Response<String> cabinetVersion(@RequestParam(value = "randomCode", required = false) String code) {
        cabinetChipBusiness.cabinetVersion(code);
        return ResponseHelper.success("存入成功");
    }

    @ApiOperation("查看版本号")
    @PostMapping("/viewVersion")
    public Response<Map<String, String>> currentVersion(@RequestParam(value = "randomCode", required = false) String code) {
        return ResponseHelper.success(cabinetChipBusiness.currentVersion(code));
    }

    @ApiOperation("芯片升级")
    @PostMapping("/upgrade")
    public Response<String> upgrade(@RequestParam(value = "randomCode") String code, @RequestParam Long fileId) {
        cabinetChipBusiness.upgrade(code, fileId);
        return ResponseHelper.success("正在升级...");
    }
}
