package com.sqx.modules.scBrowse.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.scBrowse.service.ScBrowseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 浏览记录-用户端
 */
@Slf4j
@RestController
@Api(value = "浏览记录-用户端", tags = {"浏览记录-用户端"})
@RequestMapping(value = "/app/scBrowse/")
public class ScBrowseController {
    @Autowired
    private ScBrowseService browseService;

    @Login
    @ApiOperation("我的浏览记录列表（我看过谁）")
    @GetMapping(value = "getMyBrowse")
    public Result getMyBrowse(@RequestAttribute("userId") Long userId, Integer page, Integer limit) {
        return Result.success().put("data", browseService.getMyBrowse(userId, page, limit));
    }

    @Login
    @ApiOperation("谁看过我")
    @GetMapping(value = "getBrowseMe")
    public Result getBrowseMe(@RequestAttribute("userId") Long userId, Integer page, Integer limit) {
        return Result.success().put("data", browseService.getBrowseMe(userId, page, limit));
    }

    @Login
    @ApiOperation("删除浏览记录")
    @GetMapping(value = "deleteBrowse")
    public Result deleteBrowse(@RequestAttribute("userId") Long userId, Long browseId) {
        return browseService.deleteBrowse(userId, browseId);
    }
}
