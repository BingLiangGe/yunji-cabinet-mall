package com.yunji.web.cabinet;

import com.yunji.cabinet.business.MaintainBusiness;
import com.yunji.cabinet.params.MaintainParam;
import com.yunji.cabinet.vo.MaintainVO;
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
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.web.cabinet
 * @Title: MaintainController
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-01 14:53:57      V1.0        huaaotian       新建类
 */
@Api(tags = "管理端-货柜管理")
@RestController
@RequestMapping("/container/maintain")
public class MaintainController {

    @Resource
    MaintainBusiness business;

    @ApiOperation("补货记录列表")
    @GetMapping("/list")
    public Response<List<MaintainVO>> list(MaintainParam param) {
        return ResponseHelper.successWithPage(business.searchPageList(param), param.getTotal());
    }

}