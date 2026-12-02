package com.sqx.modules.trendsComment.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.trendsComment.entity.TrendsComment;
import com.sqx.modules.trendsComment.service.ITrendsCommentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

/**
 * 动态评论-用户端
 *
 * @author wuChang
 * @since 2023-09-26
 */
@RestController
@Api(value = "动态评论-用户端", tags = {"动态评论-用户端"})
@RequestMapping("/app/trendsComment/")
public class AppTrendsCommentController {
    @Autowired
    private ITrendsCommentService iTrendsCommentService;

    /**
     * 新增动态评论
     *
     * @param trendsComment
     * @return
     */
    @Login
    @ApiOperation("新增或修改动态评论")
    @PostMapping(value = "saveTrendsComment")
    public Result saveTrendsComment(@RequestAttribute("userId") Long userId, TrendsComment trendsComment) {
        trendsComment.setUserId(userId);
        return iTrendsCommentService.saveTrendsComment(trendsComment);
    }

    /**
     * 删除评论
     *
     * @param commentId 评论id
     * @return
     */
    @Login
    @ApiOperation("删除评论")
    @PostMapping(value = "deleteTrendsComment")
    public Result deleteTrendsComment(Long commentId) {
        return iTrendsCommentService.removeById(commentId) ? Result.success() : Result.error();
    }
}
