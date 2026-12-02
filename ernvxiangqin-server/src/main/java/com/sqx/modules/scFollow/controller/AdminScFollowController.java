package com.sqx.modules.scFollow.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.scFollow.entity.ScFollow;
import com.sqx.modules.scFollow.service.IScFollowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 喜欢|关注-管理端
 *
 * @author wuChang
 * @since 2023-09-26
 */
@RestController
@Slf4j
@Api(value = "喜欢|关注-管理端", tags = {"喜欢|关注-管理端"})
@RequestMapping("/admin/scFollow/")
public class AdminScFollowController {
    @Autowired
    private IScFollowService iScFollowService;

    /**
     * 新增或删除喜欢|关注
     */

    @ApiOperation("新增或删除喜欢|关注")
    @PostMapping(value = "saveScFollow")
    public Result saveScFollow( ScFollow scFollow) {
        return iScFollowService.saveScFollow(scFollow);
    }

    /**
     * 获取喜欢|关注列表
     */
    @ApiOperation("获取改喜欢|关注列表")
    @GetMapping(value = "getScFollowList")
    public Result getScFollowList(Integer page, Integer limit, ScFollow scFollow) {
        return Result.success().put("data", iScFollowService.getScFollowList(page, limit, scFollow));
    }

    @ApiOperation("获取用户收藏列表")
    @GetMapping(value = "getMyScFollowList")
    public Result getMyScFollowList(Integer page, Integer limit, ScFollow scFollow) {
        return Result.success().put("data", iScFollowService.getMyScFollowList(page, limit, scFollow));
    }
}
