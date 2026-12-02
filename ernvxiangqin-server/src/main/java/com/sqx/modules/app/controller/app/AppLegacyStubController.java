package com.sqx.modules.app.controller.app;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

/**
 * 旧版陪玩/派单等业务占位接口（数据库表已不存在，返回空数据避免404）
 */
@RestController
@Api(value = "旧业务占位", tags = {"旧业务占位"})
public class AppLegacyStubController {

    private Result emptyPage() {
        Page<Object> page = new Page<>(1, 10);
        page.setRecords(Collections.emptyList());
        page.setTotal(0);
        return Result.success().put("data", page);
    }

    private Result emptyData() {
        return Result.success().put("data", null);
    }

    @GetMapping("/app/fastOrder/selectFastOrderPage")
    public Result selectFastOrderPage() {
        return emptyPage();
    }

    @GetMapping("/app/fastOrder/selectFastOrderDetails")
    public Result selectFastOrderDetails() {
        return emptyData();
    }

    @PostMapping("/app/fastOrder/insertFastOrderTake")
    public Result insertFastOrderTake() {
        return Result.error("功能已下线");
    }

    @GetMapping("/app/orderTaking/selectMyRelease")
    public Result selectMyRelease() {
        return emptyPage();
    }

    @GetMapping("/app/orderTaking/updateTakingStatus")
    public Result updateTakingStatus() {
        return Result.success();
    }

    @GetMapping("/app/orderTaking/deleteTaking")
    public Result deleteTaking() {
        return Result.success();
    }

    @GetMapping("/app/orderTaking/insertOrderTaking")
    public Result insertOrderTaking() {
        return Result.error("功能已下线");
    }

    @GetMapping("/app/orderTaking/updateTakingOrder")
    public Result updateTakingOrder() {
        return Result.error("功能已下线");
    }

    @GetMapping("/app/orderTaking/queryTakingOrder")
    public Result queryTakingOrder() {
        return emptyData();
    }

    @GetMapping("/app/appGame/queryGameName")
    public Result queryGameName() {
        return Result.success().put("data", Collections.emptyList());
    }

    @GetMapping("/app/gambit/addShare")
    public Result addShare() {
        return Result.success();
    }

    @GetMapping("/app/gambit/selectTalkRewardPage")
    public Result selectTalkRewardPage() {
        return emptyPage();
    }

    @GetMapping("/app/orders/selectMyOrder")
    public Result selectMyOrder() {
        return emptyPage();
    }

    @GetMapping("/app/orders/queryOrders")
    public Result queryOrders() {
        return emptyData();
    }

    @PostMapping("/app/orders/cancelOrder")
    public Result cancelOrder() {
        return Result.error("功能已下线");
    }

    @PostMapping("/app/orders/deleteOrder")
    public Result deleteOrder() {
        return Result.success();
    }

    @PostMapping("/app/orders/payMoney")
    public Result payMoney() {
        return Result.error("功能已下线");
    }

    @Login
    @GetMapping("/app/userFollow/insert")
    public Result userFollowInsert() {
        return Result.success();
    }

    @GetMapping("/app/selfCouponIssue/useList")
    public Result selfCouponUseList() {
        return Result.success().put("data", Collections.emptyList());
    }

    @GetMapping("/app/selfCouponUser/userList")
    public Result selfCouponUserList() {
        return emptyPage();
    }

    @PostMapping("/app/takingComment/addGoodsNum")
    public Result addGoodsNum() {
        return Result.success();
    }

    @GetMapping("/app/cash/userinfo/{userId}")
    public Result cashUserinfo(@PathVariable Long userId) {
        return emptyData();
    }
}
