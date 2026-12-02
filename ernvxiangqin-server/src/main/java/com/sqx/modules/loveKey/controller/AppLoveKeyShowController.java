package com.sqx.modules.loveKey.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.service.LoveKeyShowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 爱心钥匙展示配置-用户端（钥匙特权 / 安全通知）
 */
@RestController
@Api(value = "用户端-爱心钥匙展示", tags = {"用户端-爱心钥匙展示"})
@RequestMapping("/app/loveKeyShow/")
public class AppLoveKeyShowController {

    @Autowired
    private LoveKeyShowService loveKeyShowService;

    @ApiOperation("列表（type：1钥匙特权 2安全通知）")
    @GetMapping("list")
    public Result list(Integer type) {
        return Result.success().put("data", loveKeyShowService.pageInfo(null, null, type));
    }
}
