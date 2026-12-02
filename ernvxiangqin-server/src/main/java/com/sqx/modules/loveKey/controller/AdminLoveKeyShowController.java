package com.sqx.modules.loveKey.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.entity.LoveKeyShow;
import com.sqx.modules.loveKey.service.LoveKeyShowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 爱心钥匙展示配置-管理端（钥匙特权 / 安全通知）
 */
@RestController
@Api(value = "管理端-爱心钥匙展示", tags = {"管理端-爱心钥匙展示"})
@RequestMapping("/admin/loveKeyShow/")
public class AdminLoveKeyShowController {

    @Autowired
    private LoveKeyShowService loveKeyShowService;

    @ApiOperation("新增或修改")
    @PostMapping("save")
    public Result save(LoveKeyShow loveKeyShow) {
        return loveKeyShowService.saveInfo(loveKeyShow);
    }

    @ApiOperation("分页列表")
    @GetMapping("page")
    public Result page(Integer page, Integer limit, Integer type) {
        return Result.success().put("data", loveKeyShowService.pageInfo(page, limit, type));
    }

    @ApiOperation("列表(兼容)")
    @GetMapping("list")
    public Result list(Integer page, Integer limit, Integer type) {
        return page(page, limit, type);
    }

    @ApiOperation("删除")
    @GetMapping("delete")
    public Result delete(Long id) {
        return loveKeyShowService.deleteById(id);
    }
}
