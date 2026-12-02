package com.sqx.modules.utils.wx;

import lombok.Data;

/**
 * 微信退款请求参数
 */
@Data
public class WxRefund {

    private String appid;

    private String mch_id;

    private String nonce_str;

    private String sign;

    private String out_trade_no;

    private String out_refund_no;

    private String total_fee;

    private String refund_fee;

    private String refund_desc;
}
