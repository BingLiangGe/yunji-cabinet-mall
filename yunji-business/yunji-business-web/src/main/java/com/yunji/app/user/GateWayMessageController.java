package com.yunji.app.user;

import com.yunji.base.business.MessagesBusiness;
import com.yunji.base.params.MessageParam;
import com.yunji.base.vo.StaffNoticeVO;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.app.user
 * @FileName GateWayMessageController.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-04-15 09:54:56
 * @Description 移动端-消息模块
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-04-15 09:54:56		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Api(tags = "移动端-消息模块")
@RestController
@RequestMapping("/gateway/notice")
public class GateWayMessageController extends BaseController {
    @Resource
    MessagesBusiness business;

    /**
     * 获取消息列表
     *
     * @param type
     * @return
     */
    @GetMapping("/messageList")
    @ApiOperation("获取消息列表")
    public Response<List<StaffNoticeVO>> list(@RequestParam(value = "type", required = false) String type) {
        MessageParam param = MessageParam.builder().noticeType(type).build();
        List<StaffNoticeVO> list = business.search(param);
        return ResponseHelper.successWithPage(list);
    }

    /**
     * 获取消息详细信息
     *
     * @param noticeId
     * @return
     */
    @GetMapping("/{noticeId}")
    @ApiOperation("获取消息详细信息")
    public Response<StaffNoticeVO> getInfo(@PathVariable Long noticeId) {
        return ResponseHelper.success(business.selectNoticeInfo(noticeId));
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

}