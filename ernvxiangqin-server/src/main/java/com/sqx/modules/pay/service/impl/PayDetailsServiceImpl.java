package com.sqx.modules.pay.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.pay.dao.PayDetailsDao;
import com.sqx.modules.pay.entity.PayDetails;
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.pay.service.PayDetailsService;
import com.sqx.modules.pay.service.WxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 充值记录
 */
@Service
public class PayDetailsServiceImpl extends ServiceImpl<PayDetailsDao, PayDetails> implements PayDetailsService {

    @Autowired
    private PayDetailsDao payDetailsDao;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayService aliPayService;

    @Override
    public PageUtils selectPayDetails(int page, int limit, String startTime, String endTime, Long userId, Integer state) {
        Page<Map<String, Object>> pages = new Page<>(page, limit);
        if (state != null && state == -1) {
            state = null;
        }
        return new PageUtils(payDetailsDao.selectPayDetails(pages, startTime, endTime, userId, state));
    }

    @Override
    public Double selectSumPay(String createTime, String endTime, Long userId) {
        if (userId == null || userId == -1) {
            return payDetailsDao.selectSumPay(createTime, endTime, null);
        }
        return payDetailsDao.selectSumPay(createTime, endTime, userId);
    }

    @Override
    public Double selectSumMember(String time, Integer flag) {
        return payDetailsDao.selectSumMember(time, flag);
    }

    @Override
    public Double selectSumPayByState(String time, Integer flag, Integer state) {
        return payDetailsDao.selectSumPayByState(time, flag, state);
    }

    @Override
    public Double selectSumPayByClassify(String time, Integer flag, Integer classify, Integer payClassify) {
        return payDetailsDao.selectSumPayByClassify(time, flag, classify, payClassify);
    }

    @Override
    public Double instantselectSumPay(String date, Long userId) {
        return payDetailsDao.instantselectSumPay(date, userId);
    }

    @Override
    public HashMap<String, Object> payMessage(String date, Integer type) {
        HashMap<String, Object> hashMap = new HashMap<>();
        BigDecimal allMoney = payDetailsDao.payMessage(date, type, null);
        BigDecimal appMoney = payDetailsDao.payMessage(date, type, 1);
        BigDecimal wxAppMoney = payDetailsDao.payMessage(date, type, 2);
        BigDecimal wxRwmMoney = payDetailsDao.payMessage(date, type, 3);
        BigDecimal zfbMoney = payDetailsDao.payMessage(date, type, 4);
        BigDecimal zfbH5Money = payDetailsDao.payMessage(date, type, 5);

        hashMap.put("allMoney", allMoney);
        hashMap.put("appMoney", appMoney);
        hashMap.put("wxRwmMoney", wxRwmMoney);
        hashMap.put("wxAppMoney", wxAppMoney);
        hashMap.put("zfbMoney", zfbMoney);
        hashMap.put("zfbH5Money", zfbH5Money);
        return hashMap;
    }

    @Override
    public IPage<PayDetails> getPayDetailsList(Integer page, Integer limit, PayDetails payDetails, String startTime, String endTime) {
        Page<PayDetails> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
        }
        return baseMapper.getPayDetailsList(pages, payDetails, startTime, endTime);
    }

    @Override
    public Result refundPayDetails(Long payId) {
        if (payId == null) {
            return Result.error("订单ID不能为空");
        }
        PayDetails payDetails = baseMapper.selectById(payId);
        if (payDetails == null) {
            return Result.error("订单不存在");
        }
        if (payDetails.getState() == null || payDetails.getState() != 1) {
            return Result.error("仅支持对已支付成功的订单退款");
        }
        if (payDetails.getMoney() == null || payDetails.getMoney() <= 0) {
            return Result.error("订单金额异常，无法退款");
        }
        if (payDetails.getOrderId() == null || payDetails.getOrderId().trim().isEmpty()) {
            return Result.error("订单号异常，无法退款");
        }
        Integer classify = payDetails.getClassify();
        if (classify == null) {
            return Result.error("支付方式未知");
        }
        if (classify != 1 && classify != 2 && classify != 3 && classify != 4 && classify != 5) {
            return Result.error("暂不支持该支付方式原路退款");
        }

        // 乐观锁：防止并发重复退款（独立提交，避免与第三方退款同一事务）
        int locked = payDetailsDao.updateStateIfMatch(payId, 1, 3);
        if (locked == 0) {
            return Result.error("订单状态已变更，请勿重复退款");
        }

        BigDecimal refundMoney = BigDecimal.valueOf(payDetails.getMoney());
        boolean success;
        try {
            if (classify == 1 || classify == 2 || classify == 3) {
                success = wxService.refund(payDetails.getOrderId(), refundMoney);
            } else {
                String tradeNo = payDetails.getTradeNo() != null ? payDetails.getTradeNo() : payDetails.getOrderId();
                success = aliPayService.aliRefund(tradeNo, refundMoney);
            }
        } catch (Exception e) {
            payDetailsDao.updateStateIfMatch(payId, 3, 1);
            return Result.error("退款异常,请重试");
        }

        if (!success) {
            payDetailsDao.updateStateIfMatch(payId, 3, 1);
            String channel = (classify == 1 || classify == 2 || classify == 3) ? "微信" : "支付宝";
            return Result.error(channel + "退款失败,请检查支付配置与退款证书后重试");
        }

        return Result.success();
    }
}
