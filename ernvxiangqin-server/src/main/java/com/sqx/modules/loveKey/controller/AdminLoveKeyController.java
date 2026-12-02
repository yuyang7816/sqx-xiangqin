package com.sqx.modules.loveKey.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.entity.LoveKey;
import com.sqx.modules.loveKey.service.LoveKeyService;
import com.sqx.modules.loveKey.service.LoveKeyShowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author chengming
 * @since 2025/3/6
 */
@Api(value = "管理端-钥匙", tags = "管理端-钥匙")
@RestController
@RequestMapping("/admin/loveKey")
public class AdminLoveKeyController {
    @Autowired
    private LoveKeyService loveKeyService;
    @Autowired
    private LoveKeyShowService loveKeyShowService;

    @ApiOperation("添加钥匙")
    @GetMapping("save")
    public Result save(LoveKey loveKey) {
        return loveKeyService.saveInfo(loveKey);
    }

    @ApiOperation("更新钥匙")
    @PostMapping("update")
    public Result update(@RequestBody LoveKey loveKey) {
        return loveKeyService.updateInfo(loveKey);
    }

    @ApiOperation("删除钥匙")
    @GetMapping("delete")
    public Result delete(LoveKey loveKey) {
        return loveKeyService.delete(loveKey);
    }

    @ApiOperation("分页列表")
    @GetMapping("page")
    public Result page(Integer page, Integer limit, LoveKey loveKey) {
        return loveKeyService.pageInfo(page, limit, loveKey);
    }

    /**
     * 兼容：价格套餐列表 / 展示配置列表（带 type 时走钥匙特权/安全通知）
     */
    @ApiOperation("列表")
    @GetMapping("list")
    public Result list(Integer page, Integer limit, Integer type) {
        if (type != null) {
            return Result.success().put("data", loveKeyShowService.pageInfo(page, limit, type));
        }
        return loveKeyService.listInfo();
    }

    @ApiOperation("修改用户钥匙数量")
    @PostMapping("updateUserLoveKeyNum")
    public Result updateUserLoveKeyNum(Long userId, Integer type, Integer num) {
        return loveKeyService.updateUserLoveKeyNum(userId, type, num);
    }
}
