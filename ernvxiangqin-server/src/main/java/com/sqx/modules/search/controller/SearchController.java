package com.sqx.modules.search.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.search.entity.Search;
import com.sqx.modules.search.service.SearchService;
import com.sqx.modules.sys.controller.AbstractController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "搜索记录", tags = {"搜索记录"})
@RequestMapping(value = "/admin/search/")
public class SearchController extends AbstractController {
    @Autowired
    private SearchService searchService;

    @ApiOperation("获取指定用户的搜索记录")
    @GetMapping("getKeyWordList")
    public Result getKeyWordList( Long userId) {
        return Result.success().put("data", searchService.list(new QueryWrapper<Search>().eq("user_id", userId).orderByDesc("update_time")));
    }

}
