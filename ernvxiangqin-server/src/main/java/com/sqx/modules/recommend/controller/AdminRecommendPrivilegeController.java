package com.sqx.modules.recommend.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.recommend.entity.RecommendPrivilege;
import com.sqx.modules.recommend.service.RecommendPrivilegeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 超级推荐展示配置-管理端
 */
@RestController
@Api(value = "超级推荐展示配置-管理端", tags = {"超级推荐展示配置-管理端"})
@RequestMapping("/admin/recommendPrivilege")
public class AdminRecommendPrivilegeController {

    @Autowired
    private RecommendPrivilegeService recommendPrivilegeService;

    @ApiOperation("新增或修改")
    @RequestMapping(value = "/save", method = {RequestMethod.GET, RequestMethod.POST})
    public Result save(RecommendPrivilege privilege) {
        return recommendPrivilegeService.saveInfo(privilege);
    }

    @ApiOperation("更新(兼容)")
    @PostMapping("/update")
    public Result update(@RequestBody RecommendPrivilege privilege) {
        return recommendPrivilegeService.saveInfo(privilege);
    }

    @ApiOperation("分页列表 type：1顶部权益 2底部说明")
    @GetMapping("/page")
    public Result page(Integer page, Integer limit, Integer type) {
        return Result.success().put("data", recommendPrivilegeService.pageInfo(page, limit, type));
    }

    @ApiOperation("删除")
    @GetMapping("/delete")
    public Result delete(Integer id) {
        return recommendPrivilegeService.deleteById(id);
    }
}
