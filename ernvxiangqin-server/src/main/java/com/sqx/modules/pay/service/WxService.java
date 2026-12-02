package com.sqx.modules.pay.service;

import com.sqx.common.utils.Result;

import java.math.BigDecimal;


/**
 * @author fang
 * @date 2020/2/26
 */
public interface WxService {


    String payBack(String resXml,Integer type);

    Result payMoney(Long userId, BigDecimal money,Integer classify) throws Exception;

    boolean refund(String ordersNo, BigDecimal refundMoney);

    Result buyRecommend(Long userId, Long id, Integer classify) throws Exception;


    Result buyVip(Long userId, Long id, Integer classify) throws Exception;

    Result signActivity(Long userId, Long activityId, Integer classify) throws Exception;

    Result buyLoveKey(Long userId, Long id, Integer classify) throws Exception;

    Result buyPhone(Long userId, Long dataId, Integer classify) throws Exception;
}