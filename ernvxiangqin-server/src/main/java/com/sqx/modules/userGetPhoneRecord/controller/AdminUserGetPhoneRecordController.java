package com.sqx.modules.userGetPhoneRecord.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.userGetPhoneRecord.service.UserGetPhoneRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(value = "获取联系方式-管理端", tags = {"获取联系方式-管理端"})
@RequestMapping("/admin/userGetPhoneRecord")
public class AdminUserGetPhoneRecordController {

    @Autowired
    private UserGetPhoneRecordService userGetPhoneRecordService;

    @ApiOperation("联系方式购买记录")
    @GetMapping("/getByPhoneList")
    public Result getByPhoneList(Integer page, Integer limit, Long userId, Integer type, String status) {
        return userGetPhoneRecordService.getByPhoneList(page, limit, userId, type);
    }
}
