package com.yunji.web.cabinet;

import com.yunji.cabinet.business.CabinetShapeBusiness;
import com.yunji.cabinet.domain.CabinetShapeDO;
import com.yunji.common.annotation.Log;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.enums.common.BusinessType;
import com.yunji.common.utils.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @Package com.yunji.web.cabinet
 * FileName:	ContainerShapeController.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-01 09:31:06
 * Description:
 * 货柜外形交互
 * Modification History:
 * Author					Date						Version			Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-01 09:31:06			1.0				1.0 Version
 */
@Api(tags = "管理端-货柜外形")
@RestController
@RequestMapping("/container/shape")
public class CabinetShapeController extends BaseController {
    @Resource
    CabinetShapeBusiness business;

    @ApiOperation("查询货柜外形列表")
    @GetMapping("/list")
    public Response<List<CabinetShapeDO>> search(@Valid CabinetShapeDO shape) {
        List<CabinetShapeDO> list = business.search(shape);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("导出货柜外形列表")
    @Log(title = "货柜外形", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CabinetShapeDO shape) {
        List<CabinetShapeDO> list = business.search(shape);
        ExcelUtil<CabinetShapeDO> util = new ExcelUtil<CabinetShapeDO>(CabinetShapeDO.class);
        util.exportExcel(response, list, "货柜外形数据");
    }

    @ApiOperation("获取货柜外形详细信息")
    @GetMapping(value = "/{id}")
    public Response<CabinetShapeDO> getInfo(@PathVariable("id") Long id) {
        return ResponseHelper.success(business.select(id));
    }

    @ApiOperation("新增货柜外形")
    @Log(title = "货柜外形", businessType = BusinessType.INSERT)
    @PostMapping
    public Response<Long> create(@RequestBody CabinetShapeDO shape) {
        return ResponseHelper.success(business.create(shape));
    }

    @ApiOperation("修改货柜外形")
    @Log(title = "货柜外形", businessType = BusinessType.UPDATE)
    @PutMapping
    public Response<String> update(@RequestBody CabinetShapeDO shape) {
        business.update(shape);
        return ResponseHelper.success();
    }

    @ApiOperation("删除货柜外形")
    @Log(title = "货柜外形", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public Response<String> remove(@PathVariable Long[] ids) {
        business.delete(ids);
        return ResponseHelper.success();
    }

}
