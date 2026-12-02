package com.sqx.modules.scFollow.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.scFollow.entity.ScFollow;
import com.sqx.modules.scFollow.service.IScFollowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

/**
 * 喜欢|关注-用户端
 *
 * @author wuChang
 * @since 2023-09-26
 */
@RestController
@Slf4j
@Api(value = "喜欢|关注-用户端", tags = {"喜欢|关注-用户端"})
@RequestMapping("/app/scFollow/")
public class AppScFollowController {
    @Autowired
    private IScFollowService iScFollowService;

    /**
     * 新增或删除喜欢|关注
     *
     * @param scFollow
     * @return
     */
    @Login
    @ApiOperation("新增或删除喜欢|关注")
    @PostMapping(value = "saveScFollow")
    public Result saveScFollow(@RequestAttribute("userId") Long userId, ScFollow scFollow) {
        scFollow.setUserId(userId);
        return iScFollowService.saveScFollow(scFollow);
    }

    /**
     * 获取喜欢|关注列表
     *
     * @param page     第几页
     * @param limit    多少条
     * @param scFollow
     * @return
     */
    @Login
    @ApiOperation("获取喜欢|关注我的列表")
    @GetMapping(value = "getScFollowMyList")
    public Result getScFollowMyList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, ScFollow scFollow) {
        scFollow.setByUserId(userId);
        return Result.success().put("data", iScFollowService.getScFollowMyList(page, limit, scFollow));
    }

    /**
     * 获取喜欢|关注列表
     *
     * @param page     第几页
     * @param limit    多少条
     * @param scFollow
     * @return
     */
    @Login
    @ApiOperation("获取我喜欢|关注列表")
    @GetMapping(value = "getMyScFollowList")
    public Result getMyScFollowList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, ScFollow scFollow) {
        scFollow.setUserId(userId);
        return Result.success().put("data", iScFollowService.getMyScFollowList(page, limit, scFollow));
    }
}
