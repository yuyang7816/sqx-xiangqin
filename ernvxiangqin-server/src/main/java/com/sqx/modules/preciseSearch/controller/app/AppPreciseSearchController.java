package com.sqx.modules.preciseSearch.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.preciseSearch.service.PreciseSearchService;
import com.sqx.modules.preciseSearch.vo.PreciseSearchQuery;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(value = "精准查找-用户端", tags = {"精准查找-用户端"})
@RequestMapping("/app/preciseSearch/")
public class AppPreciseSearchController {

    @Autowired
    private PreciseSearchService preciseSearchService;

    @GetMapping("filters")
    @ApiOperation("启用中的筛选项")
    public Result filters() {
        return Result.success().put("data", preciseSearchService.listForApp());
    }

    @PostMapping("search")
    @ApiOperation("按条件查找")
    public Result search(@RequestBody PreciseSearchQuery query) {
        return Result.success().put("data", preciseSearchService.search(query));
    }
}
