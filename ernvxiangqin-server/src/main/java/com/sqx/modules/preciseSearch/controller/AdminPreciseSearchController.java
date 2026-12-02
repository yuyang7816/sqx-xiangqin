package com.sqx.modules.preciseSearch.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.preciseSearch.entity.PreciseSearchFilter;
import com.sqx.modules.preciseSearch.entity.PreciseSearchOption;
import com.sqx.modules.preciseSearch.service.PreciseSearchService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(value = "精准查找-管理端", tags = {"精准查找-管理端"})
@RequestMapping("/admin/preciseSearch/")
public class AdminPreciseSearchController {

    @Autowired
    private PreciseSearchService preciseSearchService;

    @GetMapping("list")
    @ApiOperation("筛选项列表")
    public Result list() {
        return Result.success().put("data", preciseSearchService.listForAdmin());
    }

    @PostMapping("save")
    @ApiOperation("新增或修改筛选项")
    public Result save(@RequestBody PreciseSearchFilter filter) {
        return preciseSearchService.saveFilter(filter);
    }

    @PostMapping("option/save")
    @ApiOperation("新增或修改选项")
    public Result saveOption(@RequestBody PreciseSearchOption option) {
        return preciseSearchService.saveOption(option);
    }

    @PostMapping("option/delete")
    @ApiOperation("删除选项")
    public Result deleteOption(Long id) {
        return preciseSearchService.deleteOption(id);
    }
}
