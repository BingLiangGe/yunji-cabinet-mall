package com.yunji.web.user;

import com.github.pagehelper.page.PageMethod;
import com.yunji.base.business.MessagesBusiness;
import com.yunji.base.dto.OperateReadDTO;
import com.yunji.base.params.MessageParam;
import com.yunji.base.vo.StaffNoticeVO;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.web.user
 * @Title: MessageController
 * @Description: TODO:
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-06-21 11:11:31      V1.0        huaaotian       消息Controller
 */
@Api(tags = "管理端-消息管理")
@RestController
@RequestMapping("/container/message")
public class MessageController extends BaseController {

    @Resource
    MessagesBusiness business;

    @ApiOperation("获取消息列表")
    @GetMapping("/list")
    public Response<List<StaffNoticeVO>> list(MessageParam param) {
        PageMethod.startPage(param.getPageNum(), param.getPageSize());
        List<StaffNoticeVO> list = business.search(param);
        return ResponseHelper.successWithPage(list);
    }

    /**
     * 获取未读消息个数
     *
     * @return
     */
    @GetMapping("/unread")
    @ApiOperation("获取未读消息个数")
    public Response<Integer> unread() {
        return ResponseHelper.success(business.selectUnread());
    }

    /**
     * 当前员工消息全部可读
     *
     * @return
     */
    @PutMapping("/read")
    @ApiOperation("一键已读")
    public Response<String> read() {
        business.allRead();
        return ResponseHelper.success("阅读成功");
    }

    @PutMapping("/operateRead")
    @ApiOperation("操作已读未读")
    public Response<?> operateRead(@Valid @RequestBody OperateReadDTO dto) {
        return ResponseHelper.handle(business.operateRead(dto), "操作失败");
    }


}