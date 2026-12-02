package com.sqx.modules.matchActivity.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.sqx.modules.matchActivity.service.MatchActivityService;
import com.sqx.modules.matchActivity.vo.MatchActivityVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;

/**
 * 活动-管理端
 * @author wuChang
 * @since 2024-01-29
 */
@RestController
@Api(value = "活动-管理端", tags = {"活动-管理端"})
@RequestMapping("/admin/matchActivity/")
public class MatchActivityController {
    @Autowired
    private MatchActivityService matchActivityService;
    @Autowired
    private UserService userService;

    /**
     * 新增或修改活动
     *@param matchActivity 活动
     */
    @ApiOperation("新增或修改活动")
    @PostMapping(value = "saveMatchActivity")
    public Result saveMatchActivity(@RequestBody MatchActivity matchActivity) {
        return matchActivityService.saveMatchActivity(matchActivity);
    }
    /**
     * 获取活动列表
     * @param matchActivity 活动
     */
    @ApiOperation("获取活动列表")
    @GetMapping(value = "getAdminMatchActivityList")
    public Result getAdminMatchActivityList(Integer page, Integer limit, MatchActivityVo matchActivity) {

        return Result.success().put("data", matchActivityService.getAdminMatchActivityList(page, limit, matchActivity));
    }

    /**
     * 删除活动
     *@param activityId 活动id
     */
    @ApiOperation("删除活动")
    @PostMapping(value = "deleteMatchActivityById")
    public Result deleteMatchActivityById(Long activityId) {

        return matchActivityService.removeById(activityId) ? Result.success() : Result.error();
    }


    /**
     * 获取活动详情
     *@param activityId 活动id
     */
    @ApiOperation("获取活动详情")
    @GetMapping(value = "getMatchActivityById")
    public Result getMatchActivityById(Long activityId) {
        return Result.success().put("data", matchActivityService.getById(activityId));
    }

    /**
     * 获取指定用户的报名活动列表
     * @param userId 用户id
     * @param page 第几页
     * @param limit 多少条
     * @param matchActivity 查询条件
     * @return
     */
    @ApiOperation("获取指定用户的报名活动列表")
    @GetMapping(value = "getMySignActivityList")
    public Result getMySignActivityList(Long userId, Integer page, Integer limit, MatchActivityVo matchActivity) {
        return Result.success().put("data", matchActivityService.getMySignActivityList(userId, page, limit, matchActivity));
    }

    @ApiOperation("获取指定活动的报名用户列表")
    @GetMapping(value = "getActivityUserList")
    public Result getActivityUserList( Integer page, Integer limit,MatchActivity matchActivity){
        return Result.success().put("data", userService.getActivityUserList(page, limit, matchActivity));
    }

    @ApiOperation("获取红娘接管的活动列表")
    @GetMapping(value = "getMatcherSignActivityList")
    public Result getMatcherSignActivityList( Long userId, Integer page, Integer limit, MatchActivityVo matchActivity) {
        matchActivity.setMatchUserId(userId);
        return Result.success().put("data", matchActivityService.getUserMatchActivityList(page, limit, userId, matchActivity));
    }
}