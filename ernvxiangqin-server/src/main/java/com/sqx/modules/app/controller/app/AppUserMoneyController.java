package com.sqx.modules.app.controller.app;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/app/userMoney")
@Api(value = "用户钱包-管理端", tags = {"用户钱包-管理端"})
public class AppUserMoneyController {

    private final UserMoneyService userMoneyService;
    private final UserMoneyDetailsService userMoneyDetailsService;

    public AppUserMoneyController(UserMoneyService userMoneyService, UserMoneyDetailsService userMoneyDetailsService) {
        this.userMoneyService = userMoneyService;
        this.userMoneyDetailsService = userMoneyDetailsService;
    }

    @GetMapping("/selectMyMoney")
    @Login
    @ApiOperation("我的钱包余额")
    public Result selectMyMoney(@RequestAttribute Long userId) {
        return Result.success().put("data", userMoneyService.selectUserMoneyByUserId(userId));
    }

    /**
     * 我的收益
     */
    @GetMapping("/selectMyProfit")
    @Login
    @ApiOperation("我的收益")
    public Result selectMyProfit(@RequestAttribute Long userId) {
        return Result.success().put("data", userMoneyService.selectMyProfit(userId));
    }

    /**
     * 余额明细
     */
    @GetMapping("/balanceDetailed")
    @Login
    @ApiOperation("余额明细")
    public Result balanceDetailed(@RequestAttribute Long userId, Integer page, Integer limit) {
        return Result.success().put("data", userMoneyService.balanceDetailed(page, limit, userId, 1));
    }

    @GetMapping("/balanceIncome")
    @Login
    @ApiOperation("收益明细")
    public Result balanceIncome(@RequestAttribute Long userId, Integer page, Integer limit) {
        return Result.success().put("data", userMoneyService.balanceDetailed(page, limit, userId, 2));
    }


    @Login
    @PostMapping("/rechargeMoney")
    @ApiOperation("充值余额")
    public Result RechargeMoney(@RequestAttribute Long userId, BigDecimal money, Integer classify) throws Exception {
        return userMoneyService.rechargeMoney(userId, money, classify);
    }

    @Login
    @GetMapping("/selectConsortiaPersonMoneyDetails")
    @ApiOperation("团队成员收益明细")
    public Result selectConsortiaPersonMoneyDetails(@RequestAttribute Long userId, Integer page, Integer limit, Long byUserId, Integer classify) {
        Page<UserMoneyDetails> pages = new Page<>(page == null ? 1 : page, limit == null ? 10 : limit);
        QueryWrapper<UserMoneyDetails> wrapper = new QueryWrapper<UserMoneyDetails>()
                .eq("user_id", userId)
                .orderByDesc("create_time");
        if (byUserId != null) {
            wrapper.eq("by_user_id", byUserId);
        }
        if (classify != null) {
            wrapper.eq("classify", classify);
        }
        IPage<UserMoneyDetails> result = userMoneyDetailsService.page(pages, wrapper);
        return Result.success().put("data", result);
    }

}
