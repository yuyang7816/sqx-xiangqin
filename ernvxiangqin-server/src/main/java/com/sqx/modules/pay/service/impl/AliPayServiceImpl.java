package com.sqx.modules.pay.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradeAppPayModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.request.AlipayTradeAppPayRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.request.AlipayTradeWapPayRequest;
import com.alipay.api.response.AlipayTradeAppPayResponse;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.loveKey.entity.LoveKey;
import com.sqx.modules.loveKey.service.LoveKeyService;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.sqx.modules.matchActivity.service.MatchActivityService;
import com.sqx.modules.pay.config.AliPayConstants;
import com.sqx.modules.pay.dao.PayDetailsDao;
import com.sqx.modules.pay.entity.PayDetails;
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.recommend.entity.SuperRecommend;
import com.sqx.modules.recommend.service.RecommendService;
import com.sqx.modules.vipDetails.entity.VipDetails;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import com.sqx.modules.userGetPhoneRecord.service.UserGetPhoneRecordService;
import com.sqx.modules.vipDetails.service.VipDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

import static com.sqx.modules.utils.wx.WxPayUtils.getGeneralOrder;

@Service
@Slf4j
public class AliPayServiceImpl implements AliPayService {
    @Autowired
    CommonInfoService commonInfoService;
    @Autowired
    private PayDetailsDao payDetailsDao;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    @Autowired
    private VipDetailsService vipDetailsService;
    @Autowired
    private MatchActivityService activityService;
    @Autowired
    private LoveKeyService loveKeyService;
    @Autowired
    private RecommendService recommendService;
    @Autowired
    private IUserDataService userDataService;
    @Lazy
    @Autowired
    private UserGetPhoneRecordService userGetPhoneRecordService;

    @Override
    public Result payMoney(Long userId, BigDecimal money, Integer classify) {
        CommonInfo one = commonInfoService.findOne(19);
        CommonInfo one3 = commonInfoService.findOne(12);
        String name = one3 == null ? "余额充值" : one3.getValue();
        String generalOrder = getGeneralOrder();
        String url = one.getValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getValue() + "/my/wallet/qianbao";
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(sdf.format(new Date()));
        payDetails.setOrderId(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setMoney(money.doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(1);
        payDetailsDao.insert(payDetails);
        if (classify == 4) {
            return payApp(generalOrder, name, money, url);
        }
        return payH5(generalOrder, name, money, url, returnUrl);
    }

    public Result payApp(String generalOrder, String name, BigDecimal money, String url) {
        try {
            //实例化客户端
            AlipayClient alipayClient = new DefaultAlipayClient("https://openapi.alipay.com/gateway.do", commonInfoService.findOne(63).getValue(), commonInfoService.findOne(65).getValue(), "json", AliPayConstants.CHARSET, commonInfoService.findOne(64).getValue(), "RSA2");
            //实例化具体API对应的request类,类名称和接口名称对应,当前调用接口名称：alipay.trade.app.pay
            AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
            //SDK已经封装掉了公共参数，这里只需要传入业务参数。以下方法为sdk的model入参方式(model和biz_content同时存在的情况下取biz_content)。
            AlipayTradeAppPayModel model = new AlipayTradeAppPayModel();
            model.setBody(name);
            model.setSubject(name);
            model.setOutTradeNo(generalOrder);
            model.setTimeoutExpress("30m");
            model.setTotalAmount(String.valueOf(money));
            model.setProductCode("QUICK_MSECURITY_PAY");
            request.setBizModel(model);
            request.setNotifyUrl(url);
            AlipayTradeAppPayResponse response = alipayClient.sdkExecute(request);
            if (response.isSuccess()) {
                return Result.success().put("data", response.getBody());
            } else {
                return Result.error("获取订单失败！");
            }
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        return Result.error(-100, "获取订单失败！");
    }

    public Result payH5(String generalOrder, String name, BigDecimal money, String url, String returnUrl) {
        try {
            AlipayClient alipayClient = new DefaultAlipayClient("https://openapi.alipay.com/gateway.do", commonInfoService.findOne(63).getValue(), commonInfoService.findOne(65).getValue(), "json", AliPayConstants.CHARSET, commonInfoService.findOne(64).getValue(), "RSA2");
            AlipayTradeWapPayRequest alipayRequest = new AlipayTradeWapPayRequest();
            JSONObject order = new JSONObject();
            order.put("out_trade_no", generalOrder); //订单号
            order.put("subject", name); //商品标题
            order.put("product_code", "QUICK_WAP_WAY");
            order.put("body", name);//商品名称
            order.put("total_amount", money); //金额
            alipayRequest.setBizContent(order.toString());
            //在公共参数中设置回跳和通知地址
            alipayRequest.setNotifyUrl(url);
            //通知页面地址
            alipayRequest.setReturnUrl(returnUrl);
            String form = alipayClient.pageExecute(alipayRequest).getBody();
            return Result.success().put("data", form);
        } catch (AlipayApiException e) {
            log.error("CreatPayOrderForH5", e);
        }
        return Result.error("获取订单信息错误！");
    }

    @Override
    public boolean aliRefund(String tradeNo,BigDecimal refundMoney) {
        PayDetails payDetails = payDetailsDao.selectOne(new QueryWrapper<PayDetails>().eq("trade_no", tradeNo));
        if (payDetails == null) {
            payDetails = payDetailsDao.selectByOrderId(tradeNo);
        }
        if (payDetails == null) {
            return false;
        }
        if (refundMoney == null) {
            if (payDetails.getMoney() == null) {
                return false;
            }
            refundMoney = BigDecimal.valueOf(payDetails.getMoney());
        }
        try {
            AlipayClient alipayClient = new DefaultAlipayClient("https://openapi.alipay.com/gateway.do", commonInfoService.findOne(63).getValue(), commonInfoService.findOne(65).getValue(), "json", AliPayConstants.CHARSET, commonInfoService.findOne(64).getValue(), "RSA2");
            AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
            AlipayTradeRefundModel model = new AlipayTradeRefundModel();
            model.setOutTradeNo(payDetails.getOrderId()); //订单号
            model.setRefundAmount(refundMoney.toPlainString()); //退款金额
            model.setOutRequestNo(getGeneralOrder()); //退款请求号，每次退款需唯一
            request.setBizModel(model);
            AlipayTradeRefundResponse response = alipayClient.execute(request);
            if (response.isSuccess()) {
                return true;
            }
            log.error("支付宝退款失败，订单号: {} subMsg: {}", payDetails.getOrderId(), response.getSubMsg());
            return false;
        } catch (AlipayApiException e) {
            e.printStackTrace();
            log.error("支付宝退款失败！，订单号" + payDetails.getOrderId() + "，失败原因：" + e.getMessage(), e);
        }
        return false;
    }

    @Override
    public Result buyRecommend(Long userId, Long id, Integer classify) {
        SuperRecommend recommend = recommendService.getById(id);
        if (recommend == null) {
            return Result.error("推荐套餐不存在");
        }
        CommonInfo one = commonInfoService.findOne(19);
        CommonInfo one3 = commonInfoService.findOne(12);
        String name = one3 == null ? "强力推荐" : one3.getValue();
        String generalOrder = getGeneralOrder();
        String url = one.getValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getValue() + "/package/pages/detail/tuijian";
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(sdf.format(new Date()));
        payDetails.setOrderId(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setMoney(recommend.getPrice().doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(3);
        payDetails.setParentId(id);
        payDetailsDao.insert(payDetails);
        if (classify == 4) {
            return payApp(generalOrder, name, recommend.getPrice(), url);
        }
        return payH5(generalOrder, name, recommend.getPrice(), url, returnUrl);
    }

    @Override
    public Result buyVip(Long userId, Long id, Integer classify) {
        VipDetails vipDetails = vipDetailsService.getById(id);
        if (vipDetails == null || vipDetails.getIsEnable() == 0) {
            return Result.error("会员配置不存在或未启用");
        }
        CommonInfo one = commonInfoService.findOne(19);
        CommonInfo one3 = commonInfoService.findOne(12);
        String name = one3 == null ? "会员购买" : one3.getValue();
        String generalOrder = getGeneralOrder();
        String url = one.getValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getValue() + "/my/vip/index";
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(sdf.format(new Date()));
        payDetails.setOrderId(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setMoney(vipDetails.getMoney().doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(2);
        payDetails.setParentId(id);
        payDetailsDao.insert(payDetails);
        if (classify == 4) {
            return payApp(generalOrder, name, vipDetails.getMoney(), url);
        }
        return payH5(generalOrder, name, vipDetails.getMoney(), url, returnUrl);


    }

    @Override
    public Result signActivity(Long userId, Long activityId, Integer classify) {
        MatchActivity matchActivity = activityService.getById(activityId);
        CommonInfo one = commonInfoService.findOne(19);
        CommonInfo one3 = commonInfoService.findOne(12);
        String name = one3 == null ? "报名活动" : one3.getValue();
        String generalOrder = getGeneralOrder();
        String url = one.getValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getValue() + "/my/Events/huodong";
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(sdf.format(new Date()));
        payDetails.setOrderId(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setMoney(matchActivity.getMoney().doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(4);
        payDetails.setParentId(activityId);
        payDetailsDao.insert(payDetails);
        if (classify == 4) {
            return payApp(generalOrder, name, matchActivity.getMoney(), url);
        }
        return payH5(generalOrder, name, matchActivity.getMoney(), url, returnUrl);

    }

    @Override
    public Result buyLoveKey(Long userId, Long id, Integer classify) {
        LoveKey loveKey = loveKeyService.getById(id);
        if (loveKey == null) {
            return Result.error("钥匙信息不存在");
        }

        CommonInfo one = commonInfoService.findOne(19);
        CommonInfo one3 = commonInfoService.findOne(12);
        String name = one3 == null ? "钥匙购买" : one3.getValue();
        String generalOrder = getGeneralOrder();
        String url = one.getValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getValue() + "/my/vip/index";
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(sdf.format(new Date()));
        payDetails.setOrderId(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setMoney(loveKey.getPrice().doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(5);
        payDetails.setParentId(id);
        payDetailsDao.insert(payDetails);
        if (classify == 4) {
            return payApp(generalOrder, name, loveKey.getPrice(), url);
        }

        return payH5(generalOrder, name, loveKey.getPrice(), url, returnUrl);
    }

    @Override
    public Result buyPhone(Long userId, Long dataId, Integer classify) {
        UserData userData = userDataService.getById(dataId);
        if (userData == null) {
            return Result.error("资料不存在");
        }
        CommonInfo priceInfo = commonInfoService.findOne(324);
        BigDecimal price = new BigDecimal(priceInfo.getValue());
        CommonInfo one = commonInfoService.findOne(19);
        String name = "获取联系方式";
        String generalOrder = getGeneralOrder();
        String url = one.getValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getValue() + "/package/pages/game/pay";
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(sdf.format(new Date()));
        payDetails.setOrderId(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setMoney(price.doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(6);
        payDetails.setParentId(dataId);
        payDetailsDao.insert(payDetails);
        if (classify == 4) {
            return payApp(generalOrder, name, price, url);
        }
        return payH5(generalOrder, name, price, url, returnUrl);
    }
}
