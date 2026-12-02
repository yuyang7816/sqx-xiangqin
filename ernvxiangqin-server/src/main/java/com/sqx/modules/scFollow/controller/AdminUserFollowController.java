package com.sqx.modules.scFollow.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.scFollow.entity.ScFollow;
import com.sqx.modules.scFollow.service.IScFollowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(value = "用户关注-管理端", tags = {"用户关注-管理端"})
@RequestMapping("/admin/user")
public class AdminUserFollowController {

    @Autowired
    private IScFollowService scFollowService;

    @ApiOperation("关注/取关")
    @PostMapping("/insert")
    public Result insert(Long userId, Long followUserId) {
        if (userId == null || followUserId == null) {
            return Result.error("参数错误");
        }
        ScFollow scFollow = new ScFollow();
        scFollow.setUserId(userId);
        scFollow.setByUserId(followUserId);
        scFollow.setType(1);
        return scFollowService.saveScFollow(scFollow);
    }
}
