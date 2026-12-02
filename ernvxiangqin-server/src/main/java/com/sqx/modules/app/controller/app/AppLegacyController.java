package com.sqx.modules.app.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.app.utils.JwtUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/app")
@Api(value = "APP兼容接口", tags = {"APP兼容接口"})
public class AppLegacyController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtils jwtUtils;

    @Login
    @ApiOperation("获取用户信息(兼容旧路径)")
    @PostMapping("/selectUserById")
    public Result selectUserById(@RequestAttribute("userId") Long loginUserId, Long userId) {
        Long targetId = userId != null ? userId : loginUserId;
        UserEntity user = userService.getById(targetId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        Map<String, Object> data = new HashMap<>();
        data.put("uuid", jwtUtils.generateToken(user.getUserId()));
        data.put("imageUrl", user.getAvatar());
        data.put("mobile", user.getPhone());
        data.put("nickName", user.getUserName());
        data.put("gender", user.getSex());
        data.put("inviterCode", user.getInviterCode());
        data.put("invitationCode", user.getInvitationCode());
        data.put("grade", user.getIsVip());
        data.put("isInvitation", user.getInviterCode() != null ? 1 : 0);
        return Result.success().put("data", data);
    }
}
