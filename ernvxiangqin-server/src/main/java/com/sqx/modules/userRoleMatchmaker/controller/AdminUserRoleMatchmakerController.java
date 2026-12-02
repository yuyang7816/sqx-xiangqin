package com.sqx.modules.userRoleMatchmaker.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.userData.vo.MatcherDataVo;
import com.sqx.modules.userRoleMatchmaker.entity.UserRoleMatchmaker;
import com.sqx.modules.userRoleMatchmaker.service.UserRoleMatchmakerService;
import com.sqx.modules.userRoleMatchmaker.vo.UserRoleMatchmakerVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 红娘接管用户-管理端
 * @author wuChang
 * @since 2024-01-25
 */
@RestController
@Api(value = "红娘接管用户-管理端", tags = {"红娘接管用户-管理端"})
@RequestMapping("/admin/userRoleMatchmaker/")
public class AdminUserRoleMatchmakerController {
    @Autowired
    private UserRoleMatchmakerService userRoleMatchmakerService;

    /**
     * 将用户分配给指定红娘
     *@param userRoleMatchmaker 红娘接管用户
     */
    @ApiOperation("将用户分配给指定红娘")
    @PostMapping(value = "saveUserRoleMatchmaker")
    public Result saveUserRoleMatchmaker(UserRoleMatchmaker userRoleMatchmaker) {
        return userRoleMatchmakerService.saveUserRoleMatchmaker(userRoleMatchmaker);
    }

    /**
     * 获取红娘接管用户列表
     * @param matcherDataVo 红娘接管用户
     */
    @ApiOperation("获取红娘接管用户列表")
    @GetMapping(value = "getAdminUserRoleMatchmakerList")
    public Result getAdminUserRoleMatchmakerList(Integer page, Integer limit, MatcherDataVo matcherDataVo) {

        return Result.success().put("data", userRoleMatchmakerService.getAdminUserRoleMatchmakerList(page, limit, matcherDataVo));
    }

    /**
     * 删除红娘接管用户
     *@param roleId 红娘接管用户id
     */
    @ApiOperation("删除红娘接管用户")
    @PostMapping(value = "deleteUserRoleMatchmakerById")
    public Result deleteUserRoleMatchmakerById(Long roleId) {

        return userRoleMatchmakerService.removeById(roleId) ? Result.success() : Result.error();
    }


    /**
     * 获取红娘接管用户详情
     *@param roleId 红娘接管用户id
     */
    @ApiOperation("获取红娘接管用户详情")
    @GetMapping(value = "getUserRoleMatchmakerById")
    public Result getUserRoleMatchmakerById(Long roleId) {
        return Result.success().put("data", userRoleMatchmakerService.getById(roleId));
    }

}