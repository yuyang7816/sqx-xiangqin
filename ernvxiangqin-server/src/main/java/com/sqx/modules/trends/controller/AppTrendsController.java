package com.sqx.modules.trends.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trends.service.ITrendsService;
import com.sqx.modules.trends.vo.TrendsVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户动态-用户端
 *
 * @author wuChang
 * @since 2023-09-26
 */
@RestController
@Api(value = "用户动态-用户端", tags = {"用户动态-用户端"})
@RequestMapping("/app/trends/")
public class AppTrendsController {
    @Autowired
    private ITrendsService iTrendsService;

    /**
     * 新增或修改用户动态
     *
     * @param trends
     * @return
     */
    @Login
    @ApiOperation("新增或修改用户动态")
    @PostMapping(value = "saveTrends")
    public Result saveTrends(@RequestAttribute("userId") Long userId, Trends trends) {
        trends.setUserId(userId);
        trends.setStatus(0);
        return iTrendsService.saveTrends(trends);
    }

    /**
     * 获取我的动态列表
     *
     * @param page     第几页
     * @param limit    多少条
     * @param trendsVo
     * @return
     */
    @Login
    @ApiOperation("获取我的动态列表")
    @GetMapping(value = "getMyTrendsList")
    public Result getMyTrendsList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, TrendsVo trendsVo) {
        trendsVo.setUserId(userId);
        return Result.success().put("data", iTrendsService.getTrendsList(page, limit, null, trendsVo));
    }

    /**
     * 获取用户动态列表
     *
     * @param page   第几页
     * @param limit  多少条
     * @return
     */
    @ApiOperation("获取用户动态列表")
    @GetMapping(value = "getTrendsList")
    public Result getTrendsList(Integer page, Integer limit,Long byUserId, TrendsVo trendsVo) {
        trendsVo.setStatus(1);
        return Result.success().put("data", iTrendsService.getTrendsList(page, limit, byUserId, trendsVo));
    }
    /**
     * 获取我关注的动态列表
     *
     * @param page     第几页
     * @param limit    多少条
     * @return
     */
    @ApiOperation("获取我关注的动态列表")
    @GetMapping(value = "getCareTrendsList")
    public Result getCareTrendsList(Integer page, Integer limit,Long userId) {

        return Result.success().put("data", iTrendsService.getCareTrendsList(page, limit,userId));
    }


    /**
     * 获取动态详情
     * @param byUserId 当前登录人用户id(没有不传)
     * @param trendsId 动态id
     * @return
     */
    @ApiOperation("获取动态详情")
    @GetMapping(value = "getTrendsInfo")
    public Result getTrendsInfo(Long byUserId, Long trendsId) {
        return Result.success().put("data", iTrendsService.getTrendsInfo(byUserId, trendsId));
    }

    /**
     * 删除用户动态
     *
     * @param trendsId 动态id
     * @return
     */
    @Login
    @ApiOperation("删除用户动态")
    @GetMapping(value = "deleteTrends")
    public Result deleteTrends(@RequestAttribute("userId") Long userId, Long trendsId) {
        return iTrendsService.deleteTrends(userId, trendsId);
    }
}
