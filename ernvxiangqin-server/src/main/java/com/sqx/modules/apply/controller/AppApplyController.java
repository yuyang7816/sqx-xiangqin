package com.sqx.modules.apply.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.apply.entity.Apply;
import com.sqx.modules.apply.service.ApplyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "申请-用户端", tags = {"申请-用户端"})
@RequestMapping("/app/apply")
public class AppApplyController {

    @Autowired
    private ApplyService applyService;

    @Login
    @ApiOperation("查询我的申请")
    @GetMapping("/selectApplyByUserIdAndClassify")
    public Result selectApplyByUserIdAndClassify(@RequestAttribute("userId") Long userId, Integer classify) {
        return applyService.selectApplyByUserIdAndClassify(userId, classify);
    }

    @Login
    @ApiOperation("提交申请")
    @PostMapping("/insertApply")
    public Result insertApply(@RequestAttribute("userId") Long userId, @RequestBody Apply apply) {
        return applyService.insertApply(userId, apply);
    }
}
