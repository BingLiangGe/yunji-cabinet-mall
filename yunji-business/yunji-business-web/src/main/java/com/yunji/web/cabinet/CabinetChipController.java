package com.yunji.web.cabinet;

import com.yunji.cabinet.business.CabinetChipBusiness;
import com.yunji.cabinet.dto.CabinetVersionDTO;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.web.cabinet
 * @FileName CabinetChipController.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-06-27 10:13:10
 * @Description 货柜芯片处理
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-27 10:13:10		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Api(tags = "管理端-货柜芯片")
@RestController
@RequestMapping("/container/chip")
public class CabinetChipController extends BaseController {
    @Resource
    private CabinetChipBusiness cabinetChipBusiness;

    @ApiOperation("批量升级")
    @PostMapping("batchUpgrade")
    public Response<String> batchUpgrade(@RequestBody CabinetVersionDTO dto) {
        cabinetChipBusiness.batchUpgrade(dto);
        return ResponseHelper.success("升级成功");
    }

    @ApiOperation("芯片升级")
    @PostMapping("/upgrade")
    public Response<String> upgrade(@RequestParam(value = "randomCode") String randomCode, @RequestParam Long fileId) {
        cabinetChipBusiness.upgrade(randomCode, fileId);
        return ResponseHelper.success("正在升级...");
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

    @ApiOperation("查询信号强度")
    @PostMapping("/viewRssi")
    public Response<String> viewRssi(@RequestParam("imei") String imei) {
        return ResponseHelper.success(cabinetChipBusiness.viewRssi(imei));
    }

}