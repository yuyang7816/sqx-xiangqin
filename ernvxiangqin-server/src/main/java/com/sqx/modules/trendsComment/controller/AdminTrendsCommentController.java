package com.sqx.modules.trendsComment.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.trendsComment.entity.TrendsComment;
import com.sqx.modules.trendsComment.service.ITrendsCommentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 动态评论-管理端
 *
 * @author wuChang
 * @since 2023-09-26
 */
@RestController
@Api(value = "动态评论-管理端", tags = {"动态评论-管理端"})
@RequestMapping("/admin/trendsComment/")
public class AdminTrendsCommentController {
    @Autowired
    private ITrendsCommentService iTrendsCommentService;

    /**
     * 获取评论列表
     *
     * @param page          第几页
     * @param limit         多少条
     * @param trendsComment
     * @return
     */
    @ApiOperation("获取评论列表")
    @GetMapping(value = "getCommentList")
    public Result getCommentList(Integer page, Integer limit, TrendsComment trendsComment) {
        return Result.success().put("data", iTrendsCommentService.getCommentList(page, limit, trendsComment));
    }

    /**
     * 新增动态评论
     *
     * @param trendsComment
     * @return
     */
    @ApiOperation("新增或修改动态评论")
    @PostMapping(value = "saveTrendsComment")
    public Result saveTrendsComment(TrendsComment trendsComment) {
        return iTrendsCommentService.saveTrendsComment(trendsComment);
    }

    /**
     * 删除评论
     *
     * @param commentId 评论id
     * @return
     */
    @ApiOperation("删除评论")
    @PostMapping(value = "deleteTrendsComment")
    public Result deleteTrendsComment(Long commentId) {
        return iTrendsCommentService.removeById(commentId) ? Result.success() : Result.error();
    }

}
