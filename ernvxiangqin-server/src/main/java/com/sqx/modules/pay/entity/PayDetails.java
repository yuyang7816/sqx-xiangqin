package com.sqx.modules.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 充值记录
 *
 * @author fang 2020-05-14
 */
@Data
@TableName("pay_details")
public class PayDetails implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 充值记录id
     */
    @TableId(type = IdType.INPUT)
    private Long id;

    /**
     * 分类 1app  2微信二维码支付  3微信小程序 公众号支付 4支付宝APP支付 5支付宝H5支付
     */
    private Integer classify;

    /**
     * 订单id
     */
    private String orderId;

    /**
     * 订单号
     */
    private String tradeNo;

    /**
     * 充值金额
     */
    private Double money;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 0待支付 1支付成功 2失败
     */
    private Integer state;
    /**
     * 关联id(如果是购买会员则是会员类型)
     */
    private Long parentId;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 支付时间
     */
    private String payTime;

    /**
     * 购买类型 1充值余额 2购买会员 3购买强力推荐 4活动报名 5购买钥匙 6获取联系方式
     */
    private Integer type;

    private String remark;

    @TableField(exist = false)
    private String phone;

    @TableField(exist = false)
    private String userName;

    @TableField(exist = false)
    private String refundContent;

    @TableField(exist = false)
    private String outRequestNo;

}
