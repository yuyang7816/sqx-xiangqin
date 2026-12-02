package com.sqx.modules.loveKey.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.loveKey.entity.LoveKey;
import com.sqx.modules.loveKey.service.LoveKeyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author chengming
 * @since 2025/3/6
 */
@Api(value = "用户端-钥匙", tags = "用户端-钥匙")
@RestController
@RequestMapping("/app/loveKey")
public class AppLoveKeyController {
    @Autowired
    private LoveKeyService loveKeyService;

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

    @ApiOperation("购买套餐列表")
    @GetMapping("list")
    public Result list() {
        return loveKeyService.listInfo();
    }

    @Login
    @ApiOperation("购买钥匙")
    @PostMapping("buyLoveKey")
    public Result buyLoveKey(@RequestAttribute("userId") Long userId, Long id, Integer classify) throws Exception {
        return loveKeyService.buyLoveKey(userId, id, classify);
    }
}
