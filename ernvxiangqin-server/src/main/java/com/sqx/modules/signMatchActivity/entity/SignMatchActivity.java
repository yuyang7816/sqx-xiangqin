package com.sqx.modules.signMatchActivity.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.annotation.IdType;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 活动报名记录
 *
 * @author wuChang
 * @since 2024-01-29
 */
@Data
@TableName("sign_match_activity")
public class SignMatchActivity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 报名id
     */
    @ApiModelProperty("报名id")
    @TableId(value = "sign_id", type = IdType.AUTO)
    private Integer signId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 活动id
     */
    @ApiModelProperty("活动id")
    private Long activityId;
    /**
     * 支付金额
     */
    @ApiModelProperty("支付金额")
    private BigDecimal payMoney;
    /**
     * 订单号
     */
    @ApiModelProperty("订单号")
    private String ordersNo;
    /**
     * 支付方式 0余额 1微信 2支付宝
     */
    @ApiModelProperty("支付方式")
    private Integer payType;
   /**
     * 支付状态 1已支付 2已取消
     */
    @ApiModelProperty("支付状态 1已支付 2已取消")
    private Integer status;
    /**
     * 性别 1男 2女
     */
    @ApiModelProperty("性别 1男 2女")
    private Integer sex;
    /**
     * 活动id
     */
    @ApiModelProperty("支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;


    @TableField(exist = false)
    private MatchActivity matchActivity;
}
