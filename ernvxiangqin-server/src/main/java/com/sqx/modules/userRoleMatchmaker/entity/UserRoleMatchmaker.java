package com.sqx.modules.userRoleMatchmaker.entity;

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

import java.time.LocalDateTime;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 红娘接管用户表
 *
 * @author wuChang
 * @since 2024-01-25
 */
@Data
@TableName("user_role_matchmaker")
public class UserRoleMatchmaker implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 关联id
     */
    @ApiModelProperty("关联id")
    @TableId(value = "role_id", type = IdType.AUTO)
    private Long roleId;

    /**
     * 接管用户id
     */
    @ApiModelProperty("接管用户id")
    private Long userId;

    /**
     * 媒人用户id
     */
    @ApiModelProperty("媒人用户id")
    private Long matchUserId;
    /**
     * 用户状态 1未牵线 2已牵线
     */
    @ApiModelProperty("用户状态 1未牵线 2已牵线")
    private Integer status;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /**
     * 牵线时间
     */
    @ApiModelProperty("牵线时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime successTime;


}
