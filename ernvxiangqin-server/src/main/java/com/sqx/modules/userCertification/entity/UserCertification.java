package com.sqx.modules.userCertification.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 实名认证
 *
 * @author wuChang
 * @since 2023-09-08
 */
@Data
@TableName("user_certification")
public class UserCertification implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户实名认证id
     */
    @ApiModelProperty("用户实名认证id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;
    /**
     * 真实姓名
     */
    @ApiModelProperty("真实姓名")
    private String realName;

    /**
     * 证件号码
     */
    @ApiModelProperty("证件号码")
    private String idNumber;

    /**
     * 身份证正面图片
     */
    @ApiModelProperty("身份证正面图片")
    private String idCardFront;

    /**
     * 身份证反面图片
     */
    @ApiModelProperty("身份证反面图片")
    private String idCardVerso;
    /**
     * 接管省
     */
    @ApiModelProperty("接管省")
    private String takeProvince;
    /**
     * 红娘手机号
     */
    @ApiModelProperty("红娘手机号")
    private String matchPhone;


    /**
     * 认证类型 1用户认证 2红娘认证
     */
    @ApiModelProperty("认证类型 1用户认证 2红娘认证")
    private Integer authType;

    /**
     * 0待审核 1已通过 2未通过
     */
    @ApiModelProperty("0待审核 1已通过 2未通过")
    private Integer status;

    /**
     * 审核原因
     */
    @ApiModelProperty("审核原因")
    private String remark;

    /**
     * 微信号
     */
    @ApiModelProperty("微信号")
    private String wxCode;
    /**
     * 微信二维码
     */
    @ApiModelProperty("微信二维码")
    private String wxImg;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 是否允许提交0是 1否
     */
    @ApiModelProperty("是否允许提交0是 1否")
    private Integer isSubmit;
    /**
     * 用户手机号
     */
    @TableField(exist = false)
    @ApiModelProperty("用户手机号")
    private String phone;
    /**
     * 用户昵称
     */
    @TableField(exist = false)
    @ApiModelProperty("用户昵称")
    private String userName;
}
