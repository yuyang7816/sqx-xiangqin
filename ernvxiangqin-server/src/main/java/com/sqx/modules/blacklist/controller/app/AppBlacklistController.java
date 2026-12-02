package com.sqx.modules.blacklist.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.blacklist.service.BlacklistService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 黑名单-用户端
 */
@Slf4j
@RestController
@Api(value = "黑名单-用户端", tags = {"黑名单-用户端"})
@RequestMapping("/app/blacklist")
public class AppBlacklistController {

    @Autowired
    private BlacklistService blacklistService;

    @Login
    @ApiOperation("加入或移出黑名单")
    @PostMapping("insertBlacklist")
    public Result insertBlacklist(@RequestAttribute("userId") Long userId, Long byUserId) {
        return blacklistService.insertBlacklist(userId, byUserId);
    }

    @Login
    @ApiOperation("查询是否已拉黑指定用户")
    @GetMapping("selectBlacklistByUserId")
    public Result selectBlacklistByUserId(@RequestAttribute("userId") Long userId, Long byUserId) {
        return Result.success().put("data", blacklistService.selectBlacklistByUserId(userId, byUserId));
    }

    @Login
    @ApiOperation("我的黑名单列表")
    @GetMapping("selectBlacklist")
    public Result selectBlacklist(@RequestAttribute("userId") Long userId, Integer page, Integer limit) {
        return Result.success().put("data", blacklistService.selectBlacklist(userId, page, limit));
    }
}
