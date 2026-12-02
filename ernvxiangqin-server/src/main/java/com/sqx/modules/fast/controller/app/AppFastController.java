package com.sqx.modules.fast.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.fast.entity.FastAntifraud;
import com.sqx.modules.fast.service.FastAntifraudService;
import com.sqx.modules.fast.service.FastFeedService;
import com.sqx.modules.fast.service.FastNavService;
import com.sqx.modules.fast.service.FastWitnessService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(value = "官方活动-用户端", tags = {"官方活动-用户端"})
@RequestMapping("/app/fast/")
public class AppFastController {

    @Autowired
    private FastNavService fastNavService;
    @Autowired
    private FastFeedService fastFeedService;
    @Autowired
    private FastAntifraudService fastAntifraudService;
    @Autowired
    private FastWitnessService fastWitnessService;

    @GetMapping("nav/list")
    @ApiOperation("入口列表")
    public Result navList() {
        return Result.success().put("data", fastNavService.listEnabled());
    }

    @GetMapping("feed/list")
    @ApiOperation("官方活动列表")
    public Result feedList(Integer page, Integer limit) {
        return Result.success().put("data", fastFeedService.listOfficialFeed(page, limit));
    }

    @GetMapping("antifraud/list")
    @ApiOperation("防诈指南列表")
    public Result antifraudList() {
        return Result.success().put("data", fastAntifraudService.listEnabled());
    }

    @GetMapping("antifraud/detail")
    @ApiOperation("防诈指南详情")
    public Result antifraudDetail(Long id) {
        if (id == null) {
            return Result.error("参数错误");
        }
        FastAntifraud article = fastAntifraudService.getById(id);
        if (article == null || article.getStatus() == null || article.getStatus() != 1) {
            return Result.error("文章不存在或已下架");
        }
        return Result.success().put("data", article);
    }

    @GetMapping("witness/list")
    @ApiOperation("幸福见证列表")
    public Result witnessList() {
        return Result.success().put("data", fastWitnessService.listEnabled());
    }
}
