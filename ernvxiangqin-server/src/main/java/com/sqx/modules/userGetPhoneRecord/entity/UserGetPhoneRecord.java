package com.sqx.modules.userGetPhoneRecord.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 获取联系方式记录
 */
@Data
@TableName("user_get_phone_record")
public class UserGetPhoneRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "record_id", type = IdType.AUTO)
    private Long recordId;

    @ApiModelProperty("购买者用户id")
    private Long userId;

    @ApiModelProperty("获取类型 1钥匙解锁 2支付购买")
    private Integer type;

    @ApiModelProperty("被获取联系方式的用户id")
    private Long buyUserId;

    @ApiModelProperty("支付金额")
    private BigDecimal money;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @TableField(exist = false)
    private String userPhone;

    @TableField(exist = false)
    private String userName;

    @TableField(exist = false)
    private String avatar;
}
