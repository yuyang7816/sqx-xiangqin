package com.sqx.modules.message.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 消息中心统计
 */
@RestController
@RequestMapping("/app/msg")
@Api(value = "消息中心", tags = {"消息中心"})
public class AppMsgController {

    @Autowired
    private UserService userService;

    @Login
    @GetMapping("/selectStat")
    @ApiOperation("消息页统计：谁看过我 / 谁收藏我 / 我收藏过 / 联系过我")
    public Result selectStat(@RequestAttribute("userId") Long userId) {
        return Result.success().put("data", userService.selectAmount(userId));
    }
}
