package com.sqx.modules.app.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(value = "短信-兼容旧路径", tags = {"短信-兼容旧路径"})
@RequestMapping("/msg")
public class LegacyMsgController {

    @Autowired
    private UserService userService;

    @ApiOperation("发送验证码(兼容旧路径)")
    @GetMapping("/sendMsg/{phone}/{state}")
    public Result sendMsg(@PathVariable String phone, @PathVariable String state) {
        return userService.sendMsg(phone, state);
    }
}
