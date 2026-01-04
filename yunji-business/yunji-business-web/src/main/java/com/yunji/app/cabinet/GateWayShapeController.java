package com.yunji.app.cabinet;

import com.yunji.cabinet.business.CabinetShapeBusiness;
import com.yunji.cabinet.domain.CabinetShapeDO;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.web.cabinet
 * @FileName GateWayCabinetShapeController.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * @Company com
 * @Version 1.0
 * @Since JDK1.8.0_201
 * @CreateTime 2024-06-10 22:46:33
 * @Description 货柜外形
 * @Modification History
 * Author					History Time			Version			Description
 * -------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-10 22:46:33		1.0				1.0
 */
@RestController
@Api(tags = "移动端-货柜外形")
@RequestMapping("/gateway/shape")
public class GateWayShapeController extends BaseController {
    @Resource
    CabinetShapeBusiness business;

    @ApiOperation("员工代理商可绑定货柜外形")
    @GetMapping("/containerShapes")
    public Response<List<CabinetShapeDO>> containerShapes(CabinetShapeDO cabinetShape) {
        return ResponseHelper.successWithPage(business.search(cabinetShape));
    }
}