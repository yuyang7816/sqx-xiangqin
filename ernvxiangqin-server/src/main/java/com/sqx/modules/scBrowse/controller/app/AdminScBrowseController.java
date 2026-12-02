package com.sqx.modules.scBrowse.controller.app;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.scBrowse.entity.ScBrowse;
import com.sqx.modules.scBrowse.service.ScBrowseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 浏览记录-管理端
 */
@Slf4j
@RestController
@Api(value = "浏览记录-管理端", tags = {"浏览记录-管理端"})
@RequestMapping(value = "/admin/scBrowse/")
public class AdminScBrowseController {
    @Autowired
    private ScBrowseService browseService;

    /**
     * 查看用户浏览记录列表
     * @param userId 用户id
     * @param page 第几页
     * @param limit 多少条
     * @return
     */
    @ApiOperation("查看用户浏览记录列表")
    @GetMapping(value = "getMyBrowse")
    public Result getMyBrowse(Long userId, Integer page, Integer limit) {
        return Result.success().put("data", browseService.getMyBrowse(userId, page, limit));
    }

    /**
     * 删除浏览记录
     * @param userId 用户id
     * @return
     */
    @ApiOperation("删除用户浏览记录")
    @GetMapping(value = "deleteBrowse")
    public Result deleteBrowse( Long userId) {

        return browseService.remove(new QueryWrapper<ScBrowse>().eq("user_id",userId))?Result.success():Result.error();
    }
}
