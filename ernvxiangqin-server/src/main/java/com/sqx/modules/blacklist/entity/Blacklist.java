package com.sqx.modules.blacklist.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sqx.modules.app.entity.UserEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 黑名单
 */
@Data
@ApiModel("黑名单")
@TableName("blacklist")
public class Blacklist implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("拉黑id")
    @TableId(value = "blacklist_id", type = IdType.AUTO)
    private Integer blacklistId;

    @ApiModelProperty("用户id（操作人）")
    private Long userId;

    @ApiModelProperty("被拉黑用户id")
    private Long byUserId;

    @ApiModelProperty("时间")
    private String createTime;

    /** 被拉黑用户信息（列表展示） */
    @TableField(exist = false)
    private UserEntity user;
}
