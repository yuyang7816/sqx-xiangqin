package com.sqx.modules.userCertification.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 实名认证-用户端
 *
 * @author wuChang
 * @since 2023-09-08
 */
@RestController
@Slf4j
@Api(value = "实名认证-用户端", tags = {"实名认证-用户端"})
@RequestMapping("/app/userCertification/")
public class AppUserCertificationController {
    @Autowired
    private IUserCertificationService iUserCertificationService;

    /**
     * 新增或修改实名认证
     *
     * @param userCertification 实名认证信息
     * @return
     */
    @Login
    @ApiOperation("新增或修改实名认证")
    @PostMapping(value = "saveUserCertification")
    public Result saveUserCertification(@RequestAttribute("userId") Long userId,@RequestBody UserCertification userCertification) {
        userCertification.setUserId(userId);
        return iUserCertificationService.saveUserCertification(userCertification);
    }

    /**
     * 获取我的实名认证信息
     */
    @Login
    @ApiOperation("获取我的实名认证信息")
    @GetMapping("getMyUserCertification")
    public Result getMyUserCertification(@RequestAttribute("userId") Long userId, Integer authType) {
        if (authType == null) {
            authType = 1;
        }
        return Result.success().put("data", iUserCertificationService.getOne(
                new QueryWrapper<UserCertification>()
                        .eq("user_id", userId)
                        .eq("auth_type", authType)
                        .last("limit 1")));
    }

    @Login
    @ApiOperation("新增或修改实名认证(兼容旧路径)")
    @PostMapping("insert")
    public Result insert(@RequestAttribute("userId") Long userId, @RequestBody UserCertification userCertification) {
        userCertification.setUserId(userId);
        return iUserCertificationService.saveUserCertification(userCertification);
    }

    @Login
    @ApiOperation("查询实名认证(兼容旧路径)")
    @GetMapping("queryInsert")
    public Result queryInsert(@RequestAttribute("userId") Long userId) {
        return getMyUserCertification(userId, 1);
    }

}
