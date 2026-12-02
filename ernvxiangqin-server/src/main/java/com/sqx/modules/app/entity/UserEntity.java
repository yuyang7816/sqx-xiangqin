package com.sqx.modules.app.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * 用户
 */
@Data
@ApiModel("用户")
@TableName("tb_user")
public class UserEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    @TableId(value = "user_id", type = IdType.AUTO)
    private Long userId;

    /**
     * 用户名
     */
    @ApiModelProperty("用户名")
    private String userName;

    /**
     * 手机号
     */
    @ApiModelProperty("手机号")
    private String phone;

    /**
     * 头像
     */
    @ApiModelProperty("头像")
    private String avatar;

    /**
     * 性别 1男 2女
     */
    @ApiModelProperty("性别 1男 2女")
    private Integer sex;

    /**
     * 年龄
     */
    @ApiModelProperty("年龄")
    private Integer age;

    /**
     * 真实姓名
     */
    @ApiModelProperty("真实姓名")
    private String realName;

    /**
     * 生日
     */
    @ApiModelProperty("生日")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    /**
     * 微信小程序openId
     */
    @ApiModelProperty("微信小程序openId")
    private String openId;

    /**
     * 微信公众号openId
     */
    @ApiModelProperty("微信公众号openId")
    private String wxOpenId;

    /**
     * 微信App  openId
     */
    @ApiModelProperty("微信App  openId")
    private String accountOpenId;

    /**
     * 收益
     */
    @ApiModelProperty("收益")
    private BigDecimal balance;

    /**
     * 密码
     */
    @ApiModelProperty("密码")
    private String password;

    /**
     * 加密盐
     */
    @ApiModelProperty("加密盐")
    private String salt;

    /**
     * 苹果id
     */
    @ApiModelProperty("苹果id")
    private String appleId;

    /**
     * 手机类型 1安卓 2ios
     */
    @ApiModelProperty("手机类型 1安卓 2ios")
    private Integer sysPhone;

    /**
     * 状态 1正常 2禁用
     */
    @ApiModelProperty("状态 1正常 2禁用")
    private Integer status;

    /**
     * 来源 APP 小程序  公众号
     */
    @ApiModelProperty("来源 APP 小程序  公众号")
    private String platform;

    /**
     * app推送id
     */
    @ApiModelProperty("app推送id")
    private String clientid;

    /**
     * 支付宝名称
     */
    @ApiModelProperty("支付宝名称")
    private String zhiFuBaoName;

    /**
     * 支付宝账号
     */
    @ApiModelProperty("支付宝账号")
    private String zhiFuBao;

    /**
     * 是否推送消息
     */
    @ApiModelProperty("是否推送消息")
    private Integer isSendMsg;

    /**
     * 微信提现图片
     */
    @ApiModelProperty("微信提现图片")
    private String wxImg;

    /**
     * 最近一条信息内容
     */
    @ApiModelProperty("最近一条信息内容")
    private String msg;

    /**
     * 用户类型 0未认证 1已认证
     */
    @ApiModelProperty("用户类型 0未认证 1已认证")
    private Integer userType;

    /**
     * 是否是红娘 1否 2是
     */
    @ApiModelProperty("是否是红娘 1否 2是")
    private Integer isMatchmaker;

    /**
     * 红娘认证状态 1待审核 2审核通过 3审核不通过
     */
    @ApiModelProperty("红娘认证状态 1待审核 2审核通过 3审核不通过")
    private Integer matchStatus;

    /**
     * 是否是会员(0不是 1是)
     */
    @ApiModelProperty("是否是会员(0不是 1是)")
    private Integer isVip;

    /**
     * 会员到期是否已提醒
     */
    @ApiModelProperty("会员到期是否已提醒")
    private Integer isPushVip;

    /**
     * vip到期时间
     */
    @ApiModelProperty("vip到期时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime vipEndTime;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 邀请码
     */
    @ApiModelProperty("邀请码")
    private String invitationCode;

    /**
     * 邀请人的邀请码
     */
    @ApiModelProperty("邀请人的邀请码")
    private String inviterCode;

    /**
     * 邀请人的上级
     */
    @ApiModelProperty("邀请人的上级")
    private String inviterInviterCode;

    /**
     * 直属佣金
     */
    @ApiModelProperty("直属佣金")
    private BigDecimal zhiRate;

    /**
     * 非直属佣金
     */
    @ApiModelProperty("非直属佣金")
    private BigDecimal feiRate;

    /**
     * 手动曝光的次数
     */
    @ApiModelProperty("手动曝光的次数")
    private Integer updateRecommendCount;

    /**
     * 是否已更新0否 1是
     */
    @ApiModelProperty("是否已更新0否 1是")
    private Integer isUpdate;

    /**
     * 每天手动曝光的次数
     */
    @ApiModelProperty("每天手动曝光的次数")
    private Integer dayRecommendCount;

    @ApiModelProperty("钥匙数量")
    private Integer loveKeyNum;

    /**
     * 打招呼剩余次数（-1 表示不限制）
     */
    @ApiModelProperty("打招呼剩余次数（-1表示不限制）")
    private Integer msgNum;

    @TableField(exist = false)
    private BigDecimal money;

    @TableField(exist = false)
    private Integer followCount;

    @TableField(exist = false)
    @ApiModelProperty("是否已完善资料 0否 1是")
    private Integer hasUserData;

}
