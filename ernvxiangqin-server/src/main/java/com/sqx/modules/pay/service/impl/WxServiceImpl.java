package com.sqx.modules.pay.service.impl;

import com.github.wxpay.sdk.WXPay;
import com.github.wxpay.sdk.WXPayConstants;
import com.github.wxpay.sdk.WXPayUtil;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.loveKey.entity.LoveKey;
import com.sqx.modules.loveKey.service.LoveKeyService;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.sqx.modules.matchActivity.service.MatchActivityService;
import com.sqx.modules.pay.config.WXConfig;
import com.sqx.modules.pay.dao.PayDetailsDao;
import com.sqx.modules.pay.entity.PayDetails;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.recommend.entity.SuperRecommend;
import com.sqx.modules.recommend.service.RecommendService;
import com.sqx.modules.signMatchActivity.service.SignMatchActivityService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import com.sqx.modules.userGetPhoneRecord.service.UserGetPhoneRecordService;
import com.sqx.modules.utils.AmountCalUtils;
import com.sqx.modules.utils.MD5Util;
import com.sqx.modules.utils.wx.WeChatPayRequest;
import com.sqx.modules.utils.wx.WxCertUtils;
import com.sqx.modules.utils.wx.WxPayUtils;
import com.sqx.modules.vipDetails.entity.VipDetails;
import com.sqx.modules.vipDetails.service.VipDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * @author fang
 * @date 2020/2/26
 */
@Service
@Slf4j
public class WxServiceImpl implements WxService {
    private static final String SPBILL_CREATE_IP = "127.0.0.1";
    private static final String TRADE_TYPE_APP = "APP";
    private static final String TRADE_TYPE_NATIVE = "NATIVE";
    private static final String TRADE_TYPE_JSAPI = "JSAPI";

    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private UserService userService;
    @Autowired
    private PayDetailsDao payDetailsDao;
    @Autowired
    private IUserDataService userDataService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private VipDetailsService vipDetailsService;
    @Autowired
    private MatchActivityService activityService;
    @Autowired
    private SignMatchActivityService signMatchActivityService;
    @Autowired
    private LoveKeyService loveKeyService;
    @Autowired
    private RecommendService recommendService;
    @Lazy
    @Autowired
    private UserGetPhoneRecordService userGetPhoneRecordService;


    private ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);


    /**
     * 微信支付订单生成
     *
     * @param moneys     支付金额 带小数点
     * @param type       类型 1app  2 二维码支付  3小程序 公众号支付
     * @param userId     用户id
     * @param outTradeNo 单号
     * @return
     * @throws Exception
     */
    private Result pay(Double moneys, Integer type, Long userId, String outTradeNo) throws Exception {
        //h5服务域名配置
        CommonInfo oneu = commonInfoService.findOne(19);
        String url;
        if (type == 3) {
            url = oneu.getValue() + "/sqx_fast/app/wxPay/notifyJsApi";
        } else if (type == 2) {
            url = oneu.getValue() + "/sqx_fast/app/wxPay/notifyMp";
        } else {
            url = oneu.getValue() + "/sqx_fast/app/wxPay/notify";
        }
        String currentTimeMillis = (System.currentTimeMillis() / 1000) + "";
        //后台服务名称
        CommonInfo one = commonInfoService.findOne(12);
        log.info("回调地址：" + url);
        Double mul = AmountCalUtils.mul(moneys, 100);
        String money = String.valueOf(mul.intValue());
        String generateNonceStr = WXPayUtil.generateNonceStr();
        WXConfig config = new WXConfig();
        //微信小程序APPID        微信公众号APPID
        if (type == 1) {
            config.setAppId(commonInfoService.findOne(74).getValue());
        } else if (type == 3) {
            config.setAppId(commonInfoService.findOne(5).getValue());
        } else {
            config.setAppId(commonInfoService.findOne(45).getValue());
        }
        //微信商户key
        config.setKey(commonInfoService.findOne(75).getValue());
        //微信商户号mchId
        config.setMchId(commonInfoService.findOne(76).getValue());
        WXPay wxpay = new WXPay(config);
        Map<String, String> data = new HashMap<>();
        data.put("appid", config.getAppID());
        data.put("mch_id", config.getMchID());
        data.put("nonce_str", generateNonceStr);
        String body = one.getValue();
        data.put("body", body);
        //生成商户订单号，不可重复
        data.put("out_trade_no", outTradeNo);
        data.put("total_fee", money);
        //自己的服务器IP地址
        data.put("spbill_create_ip", SPBILL_CREATE_IP);
        //异步通知地址（请注意必须是外网）
        data.put("notify_url", url);
        //交易类型
        data.put("trade_type", type == 1 ? TRADE_TYPE_APP : TRADE_TYPE_JSAPI);
        //附加数据，在查询API和支付通知中原样返回，该字段主要用于商户携带订单的自定义数据
        data.put("attach", "");
        data.put("sign", WXPayUtil.generateSignature(data, config.getKey(), WXPayConstants.SignType.MD5));
        if (type == 3 || type == 2) {
            UserEntity userEntity = userService.queryByUserId(userId);
            String openid = null;
            if (type == 2) {
                openid = userEntity.getOpenId();
            } else {
                openid = StringUtils.isNotBlank(userEntity.getWxOpenId())
                        ? userEntity.getWxOpenId()
                        : userEntity.getOpenId();
            }
            if (StringUtils.isBlank(openid)) {
                return Result.error("未获取到微信openid，请重新登录后再试");
            }
            data.put("openid", openid);
        }
        //使用官方API请求预付订单
        Map<String, String> response = wxpay.unifiedOrder(data);
        for (String key : response.keySet()) {
            log.info("微信支付订单微信返回参数：keys:" + key + "    value:" + response.get(key).toString());
        }
        if ("SUCCESS".equals(response.get("return_code"))) {//主要返回以下5个参数
            if (type == 1) {
                Map<String, String> param = new HashMap<>();
                param.put("appid", config.getAppID());
                param.put("partnerid", response.get("mch_id"));
                param.put("prepayid", response.get("prepay_id"));
                param.put("package", "Sign=WXPay");
                param.put("noncestr", generateNonceStr);
                param.put("timestamp", currentTimeMillis);
                param.put("sign", WXPayUtil.generateSignature(param, config.getKey(), WXPayConstants.SignType.MD5));
                param.put("outtradeno", outTradeNo);
                return Result.success().put("data", param);
            } else {
                Map<String, String> param = new HashMap<>();
                param.put("appid", config.getAppID());
                param.put("partnerid", response.get("mch_id"));
                param.put("prepayid", response.get("prepay_id"));
                param.put("noncestr", generateNonceStr);
                param.put("timestamp", currentTimeMillis);
                    /*param.put("sign", WXPayUtil.generateSignature(param, config.getKey(),
                            WXPayConstants.SignType.MD5));*/
                String stringSignTemp = "appId=" + config.getAppID() + "&nonceStr=" + generateNonceStr + "&package=prepay_id=" + response.get("prepay_id") + "&signType=MD5&timeStamp=" + currentTimeMillis + "" + "&key=" + config.getKey();
                String sign = MD5Util.md5Encrypt32Upper(stringSignTemp).toUpperCase();
                param.put("sign", sign);
                param.put("outtradeno", outTradeNo);
                param.put("package", "prepay_id=" + response.get("prepay_id"));//给前端返回的值
                param.put("mweb_url", response.get("mweb_url"));
                param.put("trade_type", response.get("trade_type"));
                param.put("return_msg", response.get("return_msg"));
                param.put("result_code", response.get("result_code"));
                param.put("signType", "MD5");
                return Result.success().put("data", param);
            }
        }
        return Result.error("获取订单失败");
    }

    @Override
    public String payBack(String resXml, Integer type) {
        WXConfig config = null;
        try {
            config = new WXConfig();
        } catch (Exception e) {
            e.printStackTrace();
        }
        log.error("进入回调了！！！");
        if (type == 1) {
            config.setAppId(commonInfoService.findOne(74).getValue());
        } else if (type == 2) {
            config.setAppId(commonInfoService.findOne(45).getValue());
        } else if (type == 3) {
            config.setAppId(commonInfoService.findOne(5).getValue());
        }
        config.setKey(commonInfoService.findOne(75).getValue());
        config.setMchId(commonInfoService.findOne(76).getValue());
        WXPay wxpay = new WXPay(config);
        String xmlBack = "";
        Map<String, String> notifyMap = null;
        try {
            notifyMap = WXPayUtil.xmlToMap(resXml);         // 调用官方SDK转换成map类型数据
            if (wxpay.isPayResultNotifySignatureValid(notifyMap)) {//验证签名是否有效，有效则进一步处理
                log.error("验证成功！！！");
                String return_code = notifyMap.get("return_code");//状态
                String out_trade_no = notifyMap.get("out_trade_no");//商户订单号
                if (return_code.equals("SUCCESS")) {
                    log.error("验证成功222！！！");
                    if (out_trade_no != null) {
                        // 注意特殊情况：订单已经退款，但收到了支付结果成功的通知，不应把商户的订单状态从退款改成支付成功
                        // 注意特殊情况：微信服务端同样的通知可能会多次发送给商户系统，所以数据持久化之前需要检查是否已经处理过了，处理了直接返回成功标志
                        //业务数据持久化
                        log.error("订单号！！！" + out_trade_no);
                        reentrantReadWriteLock.writeLock().lock();
                        try {
                            PayDetails payDetails = payDetailsDao.selectByOrderId(out_trade_no);
                            if (payDetails != null && payDetails.getState() != null && payDetails.getState() == 0) {
                                payDetails.setState(1);
                                payDetails.setPayTime(DateUtils.format(new Date()));
                                payDetails.setTradeNo(out_trade_no);
                                payDetailsDao.updateById(payDetails);
                                //余额充值
                                if (payDetails.getType() == 1) {
                                    userMoneyService.rechargeMoneyCallback(payDetails.getUserId(), BigDecimal.valueOf(payDetails.getMoney()), payDetails.getClassify());
                                    //购买VIP
                                } else if (payDetails.getType() == 2) {
                                    vipDetailsService.buyVipCallback(payDetails.getUserId(), payDetails.getParentId(), payDetails.getClassify());
                                    //购买强力推荐
                                } else if (payDetails.getType() == 3) {
                                    recommendService.buyRecommendCallback(payDetails.getUserId(), payDetails.getParentId(), payDetails.getClassify());
                                    //报名活动
                                } else if (payDetails.getType() == 4) {
                                    signMatchActivityService.paySignBack(payDetails.getUserId(), payDetails.getParentId(), BigDecimal.valueOf(payDetails.getMoney()), payDetails.getClassify(),payDetails.getTradeNo());
                                } else if (payDetails.getType() == 5) {
                                    loveKeyService.buyLoveKeyCallback(payDetails.getUserId(), payDetails.getParentId(), payDetails.getClassify());
                                } else if (payDetails.getType() == 6) {
                                    userGetPhoneRecordService.buyPhoneCallback(payDetails.getUserId(), payDetails.getParentId(), payDetails.getClassify());
                                }
                            }
                        } catch (Exception e) {
                            log.error("微信支付回调异常：" + e.getMessage(), e);
                        } finally {
                            reentrantReadWriteLock.writeLock().unlock();
                        } log.error("微信手机支付回调成功订单号:" + out_trade_no + "");
                        xmlBack = "<xml>" + "<return_code><![CDATA[SUCCESS]]></return_code>" + "<return_msg><![CDATA[OK]]></return_msg>" + "</xml> ";
                    } else {
                        log.error("微信手机支付回调成功订单号:" + out_trade_no + "");
                        xmlBack = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
                    }
                } else {
                } return xmlBack;
            } else {
                // 签名错误，如果数据里没有sign字段，也认为是签名错误
                log.error("手机支付回调通知签名错误");
                xmlBack = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
                return xmlBack;
            }
        } catch (Exception e) {
            log.error("手机支付回调通知失败" + e.getMessage(), e);
            xmlBack = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
        } return xmlBack;
    }


    public String getGeneralOrder() {
        Date date = new Date();
        String newString = String.format("%0" + 4 + "d", (int) ((Math.random() * 9 + 1) * 1000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String format = sdf.format(date);
        return format + newString;
    }

    @Override
    public Result payMoney(Long userId, BigDecimal money, Integer classify) throws Exception {
        String generalOrder = getGeneralOrder();
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(DateUtils.format(new Date()));
        payDetails.setOrderId(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setMoney(money.doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(1);
        payDetailsDao.insert(payDetails);

        return pay(money.doubleValue(), classify, userId, generalOrder);
    }

    @Override
    public Result buyVip(Long userId, Long id, Integer classify) throws Exception {
        VipDetails vipDetails = vipDetailsService.getById(id);
        if (vipDetails == null || vipDetails.getIsEnable() == 0) {
            return Result.error("会员配置不存在或未启用");
        }
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(DateUtils.format(new Date()));
        payDetails.setOrderId(getGeneralOrder());
        payDetails.setUserId(userId);
        payDetails.setMoney(vipDetails.getMoney().doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(2);
        payDetails.setParentId(id);
        payDetailsDao.insert(payDetails);
        return pay(vipDetails.getMoney().doubleValue(), classify, userId, payDetails.getOrderId());
    }

    @Override
    public Result signActivity(Long userId, Long activityId, Integer classify) throws Exception {
        MatchActivity matchActivity = activityService.getById(activityId);
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(DateUtils.format(new Date()));
        payDetails.setOrderId(getGeneralOrder());
        payDetails.setUserId(userId);
        payDetails.setMoney(matchActivity.getMoney().doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(4);
        payDetails.setParentId(activityId);
        payDetailsDao.insert(payDetails);
        return pay(matchActivity.getMoney().doubleValue(), classify, userId, payDetails.getOrderId());

    }

    @Override
    public Result buyLoveKey(Long userId, Long id, Integer classify) throws Exception {
        LoveKey loveKey = loveKeyService.getById(id);
        if (loveKey == null) {
            return Result.error("钥匙信息不存在");
        }

        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(DateUtils.format(new Date()));
        payDetails.setOrderId(getGeneralOrder());
        payDetails.setUserId(userId);
        payDetails.setMoney(loveKey.getPrice().doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(5);
        payDetails.setParentId(id);
        payDetailsDao.insert(payDetails);
        return pay(loveKey.getPrice().doubleValue(), classify, userId, payDetails.getOrderId());
    }

    @Override
    public Result buyPhone(Long userId, Long dataId, Integer classify) throws Exception {
        UserData userData = userDataService.getById(dataId);
        if (userData == null) {
            return Result.error("资料不存在");
        }
        CommonInfo priceInfo = commonInfoService.findOne(324);
        BigDecimal price = new BigDecimal(priceInfo.getValue());
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(DateUtils.format(new Date()));
        payDetails.setOrderId(getGeneralOrder());
        payDetails.setUserId(userId);
        payDetails.setMoney(price.doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(6);
        payDetails.setParentId(dataId);
        payDetailsDao.insert(payDetails);
        return pay(price.doubleValue(), classify, userId, payDetails.getOrderId());
    }

    @Override
    public Result buyRecommend(Long userId, Long id, Integer classify) throws Exception {
        SuperRecommend recommend = recommendService.getById(id);
        if (recommend == null) {
            return Result.error("推荐套餐不存在");
        }
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(DateUtils.format(new Date()));
        payDetails.setOrderId(getGeneralOrder());
        payDetails.setUserId(userId);
        payDetails.setMoney(recommend.getPrice().doubleValue());
        payDetails.setClassify(classify);
        payDetails.setType(3);
        payDetails.setParentId(id);
        payDetailsDao.insert(payDetails);
        return pay(recommend.getPrice().doubleValue(), classify, userId, payDetails.getOrderId());
    }


    private String resolveH5Domain() {
        CommonInfo h5Config = commonInfoService.findOne(19);
        if (h5Config == null || StringUtils.isBlank(h5Config.getValue())) {
            return null;
        }
        String value = h5Config.getValue().trim();
        if (value.contains("://")) {
            return value.split("://", 2)[1].split("/")[0];
        }
        return value.split("/")[0];
    }

    private String resolveWxCertPath() {
        Set<String> candidates = new LinkedHashSet<>();
        CommonInfo certConfig = commonInfoService.findOne(201);
        if (certConfig != null && StringUtils.isNotBlank(certConfig.getValue())) {
            String configPath = certConfig.getValue().trim();
            candidates.add(configPath);
            candidates.add(configPath + "/apiclient_cert.p12");
            candidates.add(configPath + "/service/apiclient_cert.p12");
        }
        String h5Domain = resolveH5Domain();
        if (StringUtils.isNotBlank(h5Domain)) {
            candidates.add("/www/wwwroot/" + h5Domain + "/service/apiclient_cert.p12");
            candidates.add("/www/wwwroot/" + h5Domain + "/apiclient_cert.p12");
        }
        candidates.add("/www/wexixin/apiclient_cert.p12");
        candidates.add("/www/wexixin/service/apiclient_cert.p12");

        for (String path : candidates) {
            String resolved = WxCertUtils.resolveCertFile(path);
            if (resolved != null && new File(resolved).isFile()) {
                log.info("使用微信退款证书: {}", resolved);
                return resolved;
            }
        }
        log.error("未找到有效的微信退款证书，已尝试路径: {}", candidates);
        return candidates.isEmpty() ? "" : new ArrayList<>(candidates).get(0);
    }

    private String resolveWxAppId(Integer payWay) {
        if (payWay == 1) {
            return commonInfoService.findOne(74).getValue();
        }
        if (payWay == 2) {
            return commonInfoService.findOne(45).getValue();
        }
        if (payWay == 3) {
            return commonInfoService.findOne(5).getValue();
        }
        return null;
    }

    @Override
    public boolean refund(String ordersNo, BigDecimal refundMoney) {
        if (ordersNo == null || ordersNo.trim().isEmpty()) {
            return false;
        }
        PayDetails payDetails = payDetailsDao.selectByOrderId(ordersNo);
        if (payDetails == null || payDetails.getMoney() == null) {
            log.error("微信退款失败，订单不存在或无金额: {}", ordersNo);
            return false;
        }
        if (refundMoney == null) {
            refundMoney = BigDecimal.valueOf(payDetails.getMoney());
        }
        Integer payWay = payDetails.getClassify();
        String appId = resolveWxAppId(payWay);
        if (appId == null) {
            log.error("微信退款失败，不支持的支付方式 classify={}", payWay);
            return false;
        }
        String mchId = commonInfoService.findOne(76).getValue();
        String apiKey = commonInfoService.findOne(75).getValue();
        String certPath = resolveWxCertPath();
        File certFile = new File(certPath);
        if (!certFile.isFile()) {
            log.error("微信退款失败，证书文件不存在或不是有效的.p12文件: {}", certPath);
            return false;
        }

        int totalFee = new BigDecimal(payDetails.getMoney().toString())
                .multiply(BigDecimal.valueOf(100)).setScale(0, RoundingMode.HALF_UP).intValue();
        int refundFee = refundMoney.multiply(BigDecimal.valueOf(100)).setScale(0, RoundingMode.HALF_UP).intValue();
        if (refundFee <= 0 || totalFee <= 0 || refundFee > totalFee) {
            log.error("微信退款失败，退款金额异常 totalFee={} refundFee={}", totalFee, refundFee);
            return false;
        }

        try {
            WxCertUtils.validateCert(certPath, mchId);
        } catch (Exception e) {
            log.error("微信退款失败，证书校验未通过: certPath={} mchId={} msg={}",
                    certPath, mchId, e.getMessage(), e);
            return false;
        }

        try {
            Map<String, String> data = new HashMap<>();
            data.put("appid", appId.trim());
            data.put("mch_id", mchId.trim());
            data.put("nonce_str", WXPayUtil.generateNonceStr());
            data.put("out_trade_no", payDetails.getOrderId());
            data.put("out_refund_no", WxPayUtils.getGeneralOrder());
            data.put("total_fee", String.valueOf(totalFee));
            data.put("refund_fee", String.valueOf(refundFee));
            data.put("refund_desc", "admin refund");
            data.put("sign", WXPayUtil.generateSignature(data, apiKey.trim(), WXPayConstants.SignType.MD5));

            String xmlParam = WXPayUtil.mapToXml(data);
            String responseXml = new WeChatPayRequest().request(
                    certPath, WxPayUtils.WX_REFUND_URL, xmlParam, true, mchId.trim());
            Map<String, String> response = WXPayUtil.xmlToMap(responseXml);
            log.info("微信退款响应，订单号: {} appId: {} 响应: {}", payDetails.getOrderId(), appId, response);
            if ("SUCCESS".equals(response.get("return_code")) && "SUCCESS".equals(response.get("result_code"))) {
                log.info("微信退款成功，订单号: {}", payDetails.getOrderId());
                return true;
            }
            log.error("微信退款失败，订单号: {} return_msg: {} err_code: {} err_code_des: {}",
                    payDetails.getOrderId(),
                    response.get("return_msg"),
                    response.get("err_code"),
                    response.get("err_code_des"));
            return false;
        } catch (Exception e) {
            log.error("微信退款异常，订单号: {} certPath: {} appId: {} mchId: {} msg: {}",
                    payDetails.getOrderId(), certPath, appId, mchId, e.getMessage(), e);
            return false;
        }
    }

}