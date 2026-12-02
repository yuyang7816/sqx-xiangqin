package com.sqx.modules.screenMoney.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.screenMoney.entity.ScreenMoney;
import com.sqx.modules.screenMoney.service.ScreenMoneyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 价格筛选-管理端
 * @author wuChang
 * @since 2023-11-20
 */
@RestController
@Api(value = "价格筛选-管理端", tags = {"价格筛选-管理端"})
@RequestMapping("/admin/screenMoney/")
public class AdminScreenMoneyController {
    @Autowired
    private ScreenMoneyService screenMoneyService;

    /**
     * 新增或修改价格筛选
     * @param screenMoney
     * @return
     */
    @ApiOperation("新增或修改价格筛选")
    @PostMapping(value = "saveScreenMoney")
    public Result saveScreenMoney(ScreenMoney screenMoney) {
        return screenMoneyService.saveScreenMoney(screenMoney);
    }

    /**
     * 获取价格筛选列表
     * @param page 第几页
     * @param limit 多少条
     * @return
     */
    @ApiOperation("获取价格筛选列表")
    @GetMapping(value = "getScreenMoneyList")
    public Result getScreenMoneyList(Integer page, Integer limit, ScreenMoney screenMoney) {

        return Result.success().put("data", screenMoneyService.getScreenMoneyList(page, limit, screenMoney));
    }

    /**
     * 删除价格筛选
     * @param screenId 搜索id
     * @return
     */
    @ApiOperation("删除价格筛选")
    @PostMapping(value = "deleteScreenMoney")
    public Result deleteScreenMoney(Long screenId) {
        return screenMoneyService.removeById(screenId) ? Result.success() : Result.error();
    }

}
