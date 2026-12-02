package com.sqx.modules.userRoleMatchmaker.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.userRoleMatchmaker.entity.UserRoleMatchmaker;
import com.sqx.modules.userRoleMatchmaker.service.UserRoleMatchmakerService;
import com.sqx.modules.userRoleMatchmaker.vo.UserRoleMatchmakerVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 红娘接管用户-用户端
 * @author wuChang
 * @since 2024-01-25
 */
@Slf4j
@RestController
@Api(value = "红娘接管用户-用户端", tags = {"红娘接管用户-用户端"})
@RequestMapping("/app/userRoleMatchmaker/")
public class AppUserRoleMatchmakerController {
    @Autowired
    private UserRoleMatchmakerService userRoleMatchmakerService;
    private final ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);
    /**
     * 红娘接管用户
     *@param userRoleMatchmaker 红娘接管用户
     */
    @Login
    @ApiOperation("红娘接管用户")
    @PostMapping(value = "saveUserRoleMatchmaker")
    public Result saveUserRoleMatchmaker(@RequestAttribute("userId") Long userId, UserRoleMatchmaker userRoleMatchmaker) {
        userRoleMatchmaker.setMatchUserId(userId);

        reentrantReadWriteLock.writeLock().lock();
        try {
            return userRoleMatchmakerService.saveUserRoleMatchmaker(userRoleMatchmaker);
        } catch (Exception e) {
            log.error("接管异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");


    }

    /**
     * 获取我接管的用户列表
     * @param userRoleMatchmakerVo 红娘接管用户
     */
    @Login
    @ApiOperation("获取我接管的用户列表")
    @GetMapping(value = "getUserRoleMatchmakerList")
    public Result getUserRoleMatchmakerList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, UserRoleMatchmakerVo userRoleMatchmakerVo) {
        userRoleMatchmakerVo.setMatchUserId(userId);
        return Result.success().put("data", userRoleMatchmakerService.getUserRoleMatchmakerList(page, limit, userRoleMatchmakerVo));
    }

    /**
     * 红娘取消接管用户
     *@param roleId 关联id
     */
    @Login
    @ApiOperation("红娘取消接管用户")
    @PostMapping(value = "deleteUserRoleMatchmakerById")
    public Result deleteUserRoleMatchmakerById(@RequestAttribute("userId") Long userId, Long roleId) {
        return userRoleMatchmakerService.deleteUserRoleMatchmakerById(userId, roleId);
    }

    /**
     * 红娘修改用户牵线状态
     * @param roleId 关联id
     * @return
     */
    @Login
    @ApiOperation("红娘修改用户牵线状态")
    @PostMapping(value = "matchUpdateStatus")
    public Result matchUpdateStatus(@RequestAttribute("userId") Long userId, Long roleId) {
        return userRoleMatchmakerService.matchUpdateStatus(userId, roleId);
    }

    @ApiOperation("获取所有已被红娘接管的用户列表")
    @GetMapping(value = "getAllUserDataList")
    public Result getAllUserDataList(Integer page, Integer limit,Long loginUserId,String city) {
        return Result.success().put("data", userRoleMatchmakerService.getAllUserDataList(page, limit,loginUserId,city));
    }

    @Login
    @ApiOperation("根据用户信息获取获取红娘联系方式")
    @GetMapping(value = "getMatchInfoByUserId")
    public Result getMatchInfoByUserId(@RequestAttribute("userId") Long loginUserId, Long userId) {
        return userRoleMatchmakerService.getMatchInfoByUserId(loginUserId,userId);
    }
}