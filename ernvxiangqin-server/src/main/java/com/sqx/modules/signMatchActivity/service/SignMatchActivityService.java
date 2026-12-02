package com.sqx.modules.signMatchActivity.service;

import com.sqx.modules.signMatchActivity.entity.SignMatchActivity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.math.BigDecimal;
import java.util.HashMap;

/**
 * 活动报名记录 服务类
 * @author wuChang
 * @since 2024-01-29
 */

public interface SignMatchActivityService extends IService<SignMatchActivity> {
    /**
     * 获取改活动报名记录列表
     */
    IPage<SignMatchActivity> getSignMatchActivityList(Integer page, Integer limit, SignMatchActivity signMatchActivity);

    Result signActivity(Long userId, Long activityId, Integer classify) throws Exception;

    //    0余额充值 1app  2微信小程序  3公众号支付 4支付宝APP支付 5支付宝H5支付
    Result paySignBack(Long userId, Long activityId, BigDecimal payMoney, Integer classify,String ordersNo);

    IPage<HashMap<String,String>> getActivityList(Long activityId, Integer page, Integer limit);

    Result cancelSignActivity(Long userId, Long activityId);

    Result cancelAdminSignActivity(Long userId, Long activityId);

}
