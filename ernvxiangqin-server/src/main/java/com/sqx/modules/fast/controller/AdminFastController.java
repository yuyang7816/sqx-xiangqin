package com.sqx.modules.fast.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.fast.entity.FastAntifraud;
import com.sqx.modules.fast.entity.FastNav;
import com.sqx.modules.fast.entity.FastWitness;
import com.sqx.modules.fast.service.FastAntifraudService;
import com.sqx.modules.fast.service.FastFeedService;
import com.sqx.modules.fast.service.FastNavService;
import com.sqx.modules.fast.service.FastWitnessService;
import com.sqx.modules.trends.entity.Trends;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "官方活动-管理端", tags = {"官方活动-管理端"})
@RequestMapping("/admin/fast/")
public class AdminFastController {

    @Autowired
    private FastNavService fastNavService;
    @Autowired
    private FastFeedService fastFeedService;
    @Autowired
    private FastAntifraudService fastAntifraudService;
    @Autowired
    private FastWitnessService fastWitnessService;

    // ---------- 入口 ----------
    @GetMapping("nav/list")
    @ApiOperation("入口分页")
    public Result navList(Integer page, Integer limit, Integer status, String name) {
        return Result.success().put("data", fastNavService.pageList(page, limit, status, name));
    }

    @PostMapping("nav/save")
    @ApiOperation("入口新增/修改")
    public Result navSave(@RequestBody FastNav nav) {
        return fastNavService.saveOrUpdateNav(nav);
    }

    @PostMapping("nav/delete")
    @ApiOperation("入口删除")
    public Result navDelete(Long id) {
        return fastNavService.deleteNav(id);
    }

    // ---------- 官方活动 ----------
    @GetMapping("feed/list")
    @ApiOperation("官方活动分页")
    public Result feedList(Integer page, Integer limit, Integer status) {
        return Result.success().put("data", fastFeedService.adminPage(page, limit, status));
    }

    @GetMapping("feed/officialUserId")
    @ApiOperation("当前官方账号ID")
    public Result officialUserId() {
        return Result.success().put("data", fastFeedService.getOfficialUserId());
    }

    @PostMapping("feed/save")
    @ApiOperation("官方活动新增/修改（需绑定用户，status：1上架 0下架）")
    public Result feedSave(Trends trends) {
        return fastFeedService.saveOfficialFeed(trends);
    }

    @PostMapping("feed/status")
    @ApiOperation("官方活动上架/下架")
    public Result feedStatus(Long trendsId, Integer status) {
        return fastFeedService.updateShelfStatus(trendsId, status);
    }

    @PostMapping("feed/delete")
    @ApiOperation("官方活动删除")
    public Result feedDelete(Long trendsId) {
        return fastFeedService.deleteOfficialFeed(trendsId);
    }

    // ---------- 防诈 ----------
    @GetMapping("antifraud/list")
    @ApiOperation("防诈文章分页")
    public Result antifraudList(Integer page, Integer limit, Integer status, String title) {
        return Result.success().put("data", fastAntifraudService.pageList(page, limit, status, title));
    }

    @PostMapping("antifraud/save")
    @ApiOperation("防诈文章新增/修改")
    public Result antifraudSave(@RequestBody FastAntifraud article) {
        return fastAntifraudService.saveOrUpdateArticle(article);
    }

    @PostMapping("antifraud/delete")
    @ApiOperation("防诈文章删除")
    public Result antifraudDelete(Long id) {
        return fastAntifraudService.deleteArticle(id);
    }

    // ---------- 见证 ----------
    @GetMapping("witness/list")
    @ApiOperation("幸福见证分页")
    public Result witnessList(Integer page, Integer limit, Integer status, String title) {
        return Result.success().put("data", fastWitnessService.pageList(page, limit, status, title));
    }

    @PostMapping("witness/save")
    @ApiOperation("幸福见证新增/修改")
    public Result witnessSave(@RequestBody FastWitness witness) {
        return fastWitnessService.saveOrUpdateWitness(witness);
    }

    @PostMapping("witness/delete")
    @ApiOperation("幸福见证删除")
    public Result witnessDelete(Long id) {
        return fastWitnessService.deleteWitness(id);
    }
}
