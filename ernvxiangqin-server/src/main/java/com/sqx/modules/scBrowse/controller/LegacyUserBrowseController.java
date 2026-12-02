package com.sqx.modules.scBrowse.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.scBrowse.entity.ScBrowse;
import com.sqx.modules.scBrowse.service.ScBrowseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(value = "访客记录-兼容旧路径", tags = {"访客记录-兼容旧路径"})
@RequestMapping("/userBrowse")
public class LegacyUserBrowseController {

    @Autowired
    private ScBrowseService browseService;

    @ApiOperation("我的访客")
    @GetMapping("/myVisitor")
    public Result myVisitor(Long userId, Integer page, Integer limit) {
        IPage<ScBrowse> data = browseService.getBrowseMe(userId, page, limit);
        return Result.success().put("data", new PageUtils(data));
    }

    @ApiOperation("删除访客记录")
    @GetMapping("/deleteMyVisitor")
    public Result deleteMyVisitor(Long id) {
        return browseService.deleteBrowse(null, id);
    }
}
