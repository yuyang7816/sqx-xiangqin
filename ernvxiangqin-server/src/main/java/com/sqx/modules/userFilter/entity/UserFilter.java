package com.sqx.modules.userFilter.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 *
 * 用户过滤
 *
 * @author wuChang
 * @since 2024-04-22
 */
@Data
@TableName("user_filter")
public class UserFilter implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 过滤id
     */
    @ApiModelProperty("过滤id")
    @TableId(value = "filter_id", type = IdType.AUTO)
    private Long filterId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 被过滤的用户id
     */
    @ApiModelProperty("被过滤的用户id")
    private Long filterUserId;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 被过滤的用户名
     */
    @TableField(exist = false)
    private String filterName;
    /**
     * 被过滤的用户手机号
     */
    @TableField(exist = false)
    private String filterPhone;

}
