package com.sqx.modules.signMatchActivity.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.signMatchActivity.entity.SignMatchActivity;
import com.sqx.modules.signMatchActivity.service.SignMatchActivityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 活动报名记录-用户端
 * @author wuChang
 * @since 2024-01-29
 */
@Slf4j
@RestController
@Api(value = "活动报名记录-用户端", tags = {"活动报名记录-用户端"})
@RequestMapping("/app/signMatchActivity/")
public class SignMatchActivityController {
    @Autowired
    private SignMatchActivityService signMatchActivityService;
    private ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);

    /**
     * 用户报名
     * @param activityId 活动id
     * @param classify 支付方式（免费的可不传）  0余额支付 1app  2微信小程序  3公众号支付 4支付宝APP支付 5支付宝H5支付
     * @return
     * @throws Exception
     */
    @Login
    @ApiOperation("报名")
    @PostMapping(value = "signActivity")
    public Result signActivity(@RequestAttribute("userId") Long userId, Long activityId, Integer classify) throws Exception {
        reentrantReadWriteLock.writeLock().lock();
        try {
            return signMatchActivityService.signActivity(userId, activityId, classify);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("报名异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");


    }
    @Login
    @ApiOperation("取消报名")
    @PostMapping(value = "cancelSignActivity")
    public Result cancelSignActivity(@RequestAttribute("userId") Long userId, Long activityId)  {
        reentrantReadWriteLock.writeLock().lock();
        try {
            return signMatchActivityService.cancelSignActivity(userId, activityId);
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