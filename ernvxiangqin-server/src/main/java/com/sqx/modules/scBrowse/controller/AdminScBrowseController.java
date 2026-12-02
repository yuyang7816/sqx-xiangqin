package com.sqx.modules.scBrowse.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.scBrowse.service.ScBrowseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 浏览记录-管理端
 */
@Slf4j
@RestController
@Api(value = "浏览记录-管理端", tags = {"浏览记录-管理端"})
@RequestMapping(value = "/admin/scBrowse/")
public class AdminScBrowseController {
    @Autowired
    private ScBrowseService browseService;

    @ApiOperation("浏览记录分页 type=1看过谁 type=2谁看过他，支持昵称/手机号/用户ID筛选")
    @GetMapping(value = "getMyBrowse")
    public Result getMyBrowse(Long userId, String userName, String phone, Integer type, Integer page, Integer limit) {
        return Result.success().put("data", browseService.adminPage(userId, userName, phone, type, page, limit));
    }

    @ApiOperation("谁看过该用户")
    @GetMapping(value = "getBrowseMe")
    public Result getBrowseMe(Long userId, Integer page, Integer limit) {
        return Result.success().put("data", browseService.getBrowseMe(userId, page, limit));
    }

    @ApiOperation("删除浏览记录")
    @GetMapping(value = "deleteBrowse")
    public Result deleteBrowse(Long userId, Long browseId) {
        return browseService.deleteBrowse(userId, browseId);
    }
}
