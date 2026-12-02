package com.sqx.modules.apply.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.apply.service.ApplyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "申请-管理端", tags = {"申请-管理端"})
@RequestMapping("/apply")
public class ApplyController {

    @Autowired
    private ApplyService applyService;

    @ApiOperation("申请列表")
    @GetMapping("/selectApplyList")
    public Result selectApplyList(Integer page, Integer limit, String applyPhone, Integer status, Integer classify, String applyName) {
        return applyService.selectApplyList(page, limit, applyPhone, status, classify, applyName);
    }

    @ApiOperation("审核申请")
    @PostMapping("/auditApply")
    public Result auditApply(Integer status, String ids, String content) {
        return applyService.auditApply(status, ids, content);
    }
}
