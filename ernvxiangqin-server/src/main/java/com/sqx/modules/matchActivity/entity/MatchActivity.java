package com.sqx.modules.matchActivity.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.annotation.IdType;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModelProperty;

import java.time.LocalDateTime;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 活动
 *
 * @author wuChang
 * @since 2024-01-29
 */
@Data
@TableName("match_activity")
public class MatchActivity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 活动id
     */
    @ApiModelProperty("活动id")
    @TableId(value = "activity_id", type = IdType.AUTO)
    private Long activityId;

    /**
     * 红娘id
     */
    @ApiModelProperty("红娘id")
    private Long matchUserId;

    /**
     * 活动标题
     */
    @ApiModelProperty("活动标题")
    private String title;

    /**
     * 活动封面图
     */
    @ApiModelProperty("活动封面图")
    private String titleImg;

    /**
     * 活动轮播图
     */
    @ApiModelProperty("活动轮播图")
    private String titleCarousel;
    /**
     * 活动经度
     */
    @ApiModelProperty("活动经度")
    private Double activityLng;
    /**
     * 活动纬度
     */
    @ApiModelProperty("活动纬度")
    private Double activityLat;

    /**
     * 活动开始时间
     */
    @ApiModelProperty("活动开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * 活动结束时间
     */
    @ApiModelProperty("活动结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
 /**
     * 报名截止时间
     */
    @ApiModelProperty("报名截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime signTime;

    /**
     * 可参与省
     */
    @ApiModelProperty("可参与省")
    private String regionsProvince;

    /**
     * 活动省
     */
    @ApiModelProperty("活动省")
    private String activityProvince;

    /**
     * 活动市
     */
    @ApiModelProperty("活动市")
    private String activityCity;

    /**
     * 活动区
     */
    @ApiModelProperty("活动区")
    private String activityDistrict;

    /**
     * 详细地址
     */
    @ApiModelProperty("详细地址")
    private String activityAddress;

    /**
     * 活动对象
     */
    @ApiModelProperty("活动对象")
    private String activityObject;

    /**
     * 费用明细
     */
    @ApiModelProperty("费用明细")
    private String activityMoneyDetail;

    /**
     * 支付金额
     */
    @ApiModelProperty("支付金额")
    private BigDecimal money;

    /**
     * 已支付金额
     */
    @ApiModelProperty("已支付金额")
    private BigDecimal payMoney;
 /**
     * 已支付金额
     */
    @ApiModelProperty("已退款金额")
    private BigDecimal refundMoney;

    /**
     * 是否免费 1否 2是
     */
    @ApiModelProperty("是否免费 1否 2是")
    private Integer isFree;

    /**
     * 总人数
     */
    @ApiModelProperty("总人数")
    private Integer maxPeople;

    /**
     * 男生人数
     */
    @ApiModelProperty("男生人数")
    private Integer manPeople;

    /**
     * 女生人数
     */
    @ApiModelProperty("女生人数")
    private Integer womanPeople;

    /**
     * 现场照片
     */
    @ApiModelProperty("现场照片")
    private String activityPhoto;

    /**
     * 状态 1报名中 2已满员 3已结束
     */
    @ApiModelProperty("状态 1报名中 2已满员 3已结束")
    private Integer status;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;



}
