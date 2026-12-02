package com.sqx.modules.matchActivity.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.sqx.modules.matchActivity.service.MatchActivityService;
import com.sqx.modules.matchActivity.vo.MatchActivityVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 活动-用户端
 * @author wuChang
 * @since 2024-01-29
 */
@RestController
@Api(value = "活动-用户端", tags = {"活动-用户端"})
@RequestMapping("/app/matchActivity/")
public class AppMatchActivityController {
    @Autowired
    private MatchActivityService matchActivityService;

    /**
     * 获取活动列表
     * @param matchActivity 活动
     */
    @ApiOperation("获取活动列表")
    @GetMapping(value = "getUserMatchActivityList")
    public Result getUserMatchActivityList(Integer page, Integer limit, Long userId, MatchActivityVo matchActivity) {
        matchActivity.setStatus(1);
        return Result.success().put("data", matchActivityService.getUserMatchActivityList(page, limit, userId, matchActivity));
    }

    /**
     * 获取活动列表
     * @param activityId 活动id
     */

    @ApiOperation("获取活动详情")
    @GetMapping(value = "getMatchActivityInfo")
    public Result getMatchActivityInfo(Long activityId, Long userId) {
        return Result.success().put("data", matchActivityService.getMatchActivityInfo(activityId, userId));
    }

    /**
     * 获取指定用户的报名活动列表
     * @param page 第几页
     * @param limit 多少条
     * @param matchActivity 查询条件
     * @return
     */
    @Login
    @ApiOperation("获取我的报名活动列表")
    @GetMapping(value = "getMySignActivityList")
    public Result getMySignActivityList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, MatchActivityVo matchActivity) {

        return Result.success().put("data", matchActivityService.getMySignActivityList(userId, page, limit, matchActivity));
    }

    @Login
    @ApiOperation("红娘获取我负责的活动列表")
    @GetMapping(value = "getMatcherSignActivityList")
    public Result getMatcherSignActivityList(@RequestAttribute Long userId, Integer page, Integer limit, MatchActivityVo matchActivity) {
        matchActivity.setMatchUserId(userId);
        return Result.success().put("data", matchActivityService.getUserMatchActivityList(page, limit, userId, matchActivity));
    }
    @Login
    @ApiOperation("红娘关闭活动")
    @GetMapping(value = "matchCloseActivity")
    public Result matchCloseActivity(@RequestAttribute Long userId, Long activityId){
        return matchActivityService.matchCloseActivity(userId,activityId);
    }

}