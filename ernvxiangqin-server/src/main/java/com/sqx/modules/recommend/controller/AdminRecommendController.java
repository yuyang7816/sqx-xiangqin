package com.sqx.modules.recommend.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.recommend.entity.SuperRecommend;
import com.sqx.modules.recommend.service.RecommendService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 超级推荐配置-管理端
 */
@RestController
@Api(value = "超级推荐配置-管理端", tags = {"超级推荐配置-管理端"})
@RequestMapping("/admin/recommend")
public class AdminRecommendController {

    @Autowired
    private RecommendService recommendService;

    @ApiOperation("分页列表")
    @GetMapping("/page")
    public Result page(Integer page, Integer limit) {
        return recommendService.pageInfo(page, limit);
    }

    @ApiOperation("添加")
    @GetMapping("/save")
    public Result save(SuperRecommend recommend) {
        return recommendService.saveInfo(recommend);
    }

    @ApiOperation("修改")
    @PostMapping("/update")
    public Result update(@RequestBody SuperRecommend recommend) {
        return recommendService.updateInfo(recommend);
    }

    @ApiOperation("删除")
    @GetMapping("/delete")
    public Result delete(Integer id) {
        return recommendService.delete(id);
    }
}
