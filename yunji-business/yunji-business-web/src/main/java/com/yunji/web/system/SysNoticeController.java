package com.yunji.web.system;

import com.yunji.base.service.StaffNoticeService;
import com.yunji.common.annotation.Log;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.enums.common.BusinessType;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.system.context.SystemContext;
import com.yunji.system.service.ISysNoticeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.Assert;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 公告 信息操作处理
 *
 * @author ruoyi
 */
@Api(tags = "公告信息操作处理")
@RestController
@RequestMapping("/system/notice")
public class SysNoticeController extends BaseController {
    @Autowired
    private ISysNoticeService noticeService;

    @Autowired
    private StaffNoticeService staffNoticeService;


    /**
     * 获取通知公告列表
     */
    @ApiOperation("获取通知公告列表")
    @PreAuthorize("@ss.hasPermi('system:notice:list')")
    @GetMapping("/list")
    public Response<List<SysNoticeDO>> list(SysNoticeDO notice) {
        List<SysNoticeDO> list = staffNoticeService.selectNoticeList(notice);
        return ResponseHelper.successWithPage(list);
    }

    /**
     * 根据通知公告编号获取详细信息
     */
    @ApiOperation("根据通知公告编号获取详细信息")
    @PreAuthorize("@ss.hasPermi('system:notice:query')")
    @GetMapping(value = "/{noticeId}")
    public Response<SysNoticeDO> getInfo(@PathVariable Long noticeId) {
        return ResponseHelper.success(noticeService.selectNoticeById(noticeId));
    }

    /**
     * 新增通知公告
     */
    @ApiOperation("新增通知公告")
    @PreAuthorize("@ss.hasPermi('system:notice:add')")
    @Log(title = "通知公告", businessType = BusinessType.INSERT)
    @PostMapping
    public Response<Long> add(@Validated @RequestBody SysNoticeDO notice) {
        notice.setCreateBy(SystemContext.getUsername());
        Assert.isTrue(noticeService.insertNotice(notice), "新增失败");
        return ResponseHelper.success(notice.getNoticeId());
    }

    /**
     * 修改通知公告
     */
    @ApiOperation("修改通知公告")
    @PreAuthorize("@ss.hasPermi('system:notice:edit')")
    @Log(title = "通知公告", businessType = BusinessType.UPDATE)
    @PutMapping
    public Response<String> edit(@Validated @RequestBody SysNoticeDO notice) {
        notice.setUpdateBy(SystemContext.getUsername());
        Assert.isTrue(noticeService.updateNotice(notice), "修改失败");
        return ResponseHelper.success();
    }

    /**
     * 删除通知公告
     */
    @ApiOperation("删除通知公告")
    @PreAuthorize("@ss.hasPermi('system:notice:remove')")
    @Log(title = "通知公告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{noticeIds}")
    public Response<String> remove(@PathVariable Long[] noticeIds) {
        Assert.isTrue(noticeService.deleteNoticeByIds(noticeIds), "删除失败");
        return ResponseHelper.success();
    }
}
