package com.sqx.modules.search.controller.app;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.search.entity.Search;
import com.sqx.modules.search.service.SearchService;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 搜索记录
 *
 * @author liyuan
 * @since 2021-07-17
 */
@RestController
@RequestMapping("/app/Search/")
@Slf4j
public class AppSearchController {
    @Autowired
    private SearchService searchService;

    @Login
    @ApiOperation("获取我的搜索记录")
    @GetMapping("getMyKeyWord")
    public Result getMyKeyWord(@RequestAttribute("userId") Long userId) {
        return Result.success().put("data", searchService.list(new QueryWrapper<Search>().eq("user_id", userId).orderByDesc("update_time")));
    }

    @Login
    @ApiOperation("删除我的搜索记录")
    @GetMapping("deleteKeyWord")
    public Result deleteKeyWord(@RequestAttribute("userId") Long userId) {
        searchService.remove(new QueryWrapper<Search>().eq("user_id", userId));
        return Result.success();
    }

    @ApiOperation("获取热门搜索")
    @GetMapping("getHotKeyWord")
    public Result getHotKeyWord(){
        return Result.success().put("data", searchService.getHotKeyWord());
    }
}
