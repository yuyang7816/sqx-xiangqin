package com.sqx.modules.userFilter.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.userFilter.entity.UserFilter;
import com.sqx.modules.userFilter.service.UserFilterService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户过滤-用户端
 * @author wuChang
 * @since 2024-04-22
 */
@RestController
@Api(value = "用户过滤-管理端", tags = {"用户过滤-管理端"})
@RequestMapping("/admin/userFilter/")
public class AdminUserFilterController {
    @Autowired
    private UserFilterService userFilterService;

    /**
     * 获取用户过滤列表
     * @param userFilter 用户过滤
     */
    @ApiOperation("获取用户过滤列表")
    @GetMapping(value = "getUserFilterList")
    public Result getUserFilterList(Integer page,Integer limit,UserFilter userFilter){

        return Result.success().put("data",userFilterService.getUserFilterList(page,limit,userFilter));
    }


}