package com.yunji.web.cabinet;

import com.yunji.cabinet.business.CabinetRecordsBusiness;
import com.yunji.cabinet.domain.CabinetRecordsDO;
import com.yunji.cabinet.params.CabinetRecordsParam;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.utils.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @Package com.yunji.web.cabinet
 * FileName:	CabinetRecordsController.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-24 09:56:34
 * Description:
 * 货柜日志交互
 * Modification History:
 * Author					Date						Version			Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-24 09:56:34			1.0				1.0 Version
 */
@Api(tags = "管理端-货柜日志管理")
@RestController
@RequestMapping("/container/records")
public class CabinetRecordsController extends BaseController {
    @Resource
    private CabinetRecordsBusiness business;

    @ApiOperation("分页查询货柜日志")
    @GetMapping("/list")
    public Response<List<CabinetRecordsDO>> list(@Valid CabinetRecordsParam records) {
        List<CabinetRecordsDO> list = business.search(records);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("导出货柜日志")
    @PostMapping("/export")
    public void export(CabinetRecordsParam records) {
        records.setExport(true);
        List<CabinetRecordsDO> list = business.search(records);
        ExcelUtil<CabinetRecordsDO> util = new ExcelUtil<>(CabinetRecordsDO.class);
        util.exportExcel(response, list, "货柜日志");
    }

    /**
     * ------------------------------------------搜索栏------------------------------------------
     */
    @ApiOperation("货柜名称匹配搜索")
    @GetMapping("/searchName")
    public Response<List<String>> searchContainerName(@RequestParam("name") String name) {
        return ResponseHelper.successWithPage(business.searchContainerName(name));
    }

    @ApiOperation("用户名称匹配搜索")
    @GetMapping("/searchUserName")
    public Response<List<String>> searchUserName(@RequestParam("userName") String userName) {
        return ResponseHelper.successWithPage(business.searchUserName(userName));
    }

    @ApiOperation("网点名称匹配搜索")
    @GetMapping("/searchSiteName")
    public Response<List<String>> searchSiteName(@RequestParam("siteName") String siteName) {
        return ResponseHelper.successWithPage(business.searchSiteName(siteName));
    }
}