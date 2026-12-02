package com.sqx.modules.trendsLike.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.trendsLike.entity.TrendsLike;
import com.sqx.modules.trendsLike.service.ITrendsLikeService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

/**
 * 动态点赞
 * @author wuChang
 * @since 2023-09-27
 */
@RestController

@RequestMapping("/app/trendsLike/")
public class TrendsLikeController {
    @Autowired
    private ITrendsLikeService iTrendsLikeService;

    /**
     * 新增或修改动态点赞
     */
    @Login
    @ApiOperation("新增或修改动态点赞")
    @PostMapping(value = "saveTrendsLike")
    public Result saveTrendsLike(@RequestAttribute("userId") Long userId, TrendsLike trendsLike) {
        trendsLike.setUserId(userId);
        return iTrendsLikeService.saveTrendsLike(trendsLike);
    }

}
