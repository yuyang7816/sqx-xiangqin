package com.sqx.modules.userGetPhoneRecord.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.userGetPhoneRecord.service.UserGetPhoneRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "获取联系方式-用户端", tags = {"获取联系方式-用户端"})
@RequestMapping("/app/userGetPhoneRecord")
public class AppUserGetPhoneRecordController {

    @Autowired
    private UserGetPhoneRecordService userGetPhoneRecordService;

    @Login
    @ApiOperation("获取已解锁的手机号")
    @GetMapping("/getPostPushPhone")
    public Result getPostPushPhone(@RequestAttribute("userId") Long loginUserId, Long userId) {
        return userGetPhoneRecordService.getPostPushPhone(loginUserId, userId);
    }

    @Login
    @ApiOperation("付费购买联系方式")
    @PostMapping("/buyPhone")
    public Result buyPhone(@RequestAttribute("userId") Long userId, Long dataId, Integer classify) throws Exception {
        return userGetPhoneRecordService.buyPhone(userId, dataId, classify);
    }

    @Login
    @ApiOperation("联系方式购买记录")
    @GetMapping("/getByPhoneList")
    public Result getByPhoneList(@RequestAttribute("userId") Long userId, Integer page, Integer limit) {
        return userGetPhoneRecordService.getByPhoneList(page, limit, userId, null);
    }
}
