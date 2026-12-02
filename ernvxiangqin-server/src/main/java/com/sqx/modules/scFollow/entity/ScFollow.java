package com.sqx.modules.scFollow.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.userData.entity.UserData;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 喜欢|关注
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Data
@TableName("sc_follow")
public class ScFollow implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 关注id
     */
    @ApiModelProperty("关注id")
    @TableId(value = "follow_id", type = IdType.AUTO)
    private Integer followId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 被关注的用户id
     */
    @ApiModelProperty("被关注的用户id")
    private Long byUserId;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 类型 1关注 2喜欢
     */
    @ApiModelProperty("类型 1关注 2喜欢")
    private Integer type;

    @TableField(exist = false)
    private UserData userData;
    /**
     * 关注人的头像
     */
    @TableField(exist = false)
    private String avatar;
    /**
     * 关注人昵称
     */
    @TableField(exist = false)
    private String userName;
    /**
     * 关注人性别
     */
    @TableField(exist = false)
    private Integer sex;

    /**
     * 被关注人的头像
     */
    @TableField(exist = false)
    private String byAvatar;
    /**
     * 被关注人昵称
     */
    @TableField(exist = false)
    private String byUserName;
    /**
     * 被关注人性别
     */
    @TableField(exist = false)
    private Integer bySex;



}
