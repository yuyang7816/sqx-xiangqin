package com.sqx.modules.userFilter.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.userFilter.entity.UserFilter;
import com.sqx.modules.userFilter.service.UserFilterService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 用户过滤-用户端
 * @author wuChang
 * @since 2024-04-22
 */
@Slf4j
@RestController
@Api(value = "用户过滤-用户端", tags = {"用户过滤-用户端"})
@RequestMapping("/app/userFilter/")
public class AppUserFilterController {
    @Autowired
    private UserFilterService userFilterService;

    private final ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);
    /**
     * 新增或修改用户过滤
     *@param userFilter 用户过滤
     */
    @Login
    @ApiOperation("新增或取消用户过滤")
    @PostMapping(value = "saveUserFilter")
    public Result saveUserFilter(@RequestAttribute Long userId, UserFilter userFilter) {
        userFilter.setUserId(userId);
        reentrantReadWriteLock.writeLock().lock();
        try {
            return userFilterService.saveUserFilter(userFilter);
        } catch (Exception e) {
            log.error("操作异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }


}