package com.sqx.modules.recommend.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.recommend.service.RecommendPrivilegeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 超级推荐展示配置-用户端
 */
@RestController
@Api(value = "超级推荐展示配置-用户端", tags = {"超级推荐展示配置-用户端"})
@RequestMapping("/app/recommendPrivilege")
public class AppRecommendPrivilegeController {

    @Autowired
    private RecommendPrivilegeService recommendPrivilegeService;

    @ApiOperation("列表（type：1顶部权益 2底部说明）")
    @GetMapping("/list")
    public Result list(Integer type) {
        return Result.success().put("data", recommendPrivilegeService.pageInfo(null, null, type));
    }
}
