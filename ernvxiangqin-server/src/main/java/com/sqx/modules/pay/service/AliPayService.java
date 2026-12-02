package com.sqx.modules.pay.service;

import com.sqx.common.utils.Result;

import java.math.BigDecimal;

public interface AliPayService {
    /**
     *
     * @param userId
     * @param money 支付金额
     * @param classify 4支付宝APP支付 5支付宝H5支付
     * @return
     */
    Result payMoney(Long userId, BigDecimal money, Integer classify);

    boolean aliRefund(String tradeNo,BigDecimal refundMoney);

    Result buyRecommend(Long userId, Long id, Integer classify);

    Result buyVip(Long userId, Long id, Integer classify);

    Result signActivity(Long userId, Long activityId, Integer classify);

    Result buyLoveKey(Long userId, Long id, Integer classify);

    Result buyPhone(Long userId, Long dataId, Integer classify);
}
