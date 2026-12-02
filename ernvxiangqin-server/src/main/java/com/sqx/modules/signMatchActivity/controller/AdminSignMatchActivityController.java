package com.sqx.modules.signMatchActivity.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.signMatchActivity.service.SignMatchActivityService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 活动报名记录-用户端
 * @author wuChang
 * @since 2024-01-29
 */
@Slf4j
@RestController
@Api(value = "活动报名记录-用户端", tags = {"活动报名记录-用户端"})
@RequestMapping("/admin/signMatchActivity/")
public class AdminSignMatchActivityController {
    @Autowired
    private SignMatchActivityService signMatchActivityService;

    private ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);


    @ApiOperation("取消报名")
    @PostMapping(value = "cancelAdminSignActivity")
    public Result cancelAdminSignActivity(Long userId, Long activityId) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            return signMatchActivityService.cancelAdminSignActivity(userId, activityId);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("取消报名异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }
    @ApiOperation("获取全部报名人信息列表")
    @GetMapping(value = "getActivityList")
    public Result getActivityList(Long activityId, Integer page, Integer limit) {
        return Result.success().put("data", signMatchActivityService.getActivityList(activityId, page, limit));
    }
}