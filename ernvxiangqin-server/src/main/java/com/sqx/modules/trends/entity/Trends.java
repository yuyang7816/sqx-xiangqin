package com.sqx.modules.trends.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.trendsComment.entity.TrendsComment;
import com.sqx.modules.userData.entity.UserData;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用户动态
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Data
public class Trends implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 动态id
     */
    @ApiModelProperty("动态id")
    @TableId(value = "trends_id", type = IdType.AUTO)
    private Long trendsId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 动态图片
     */
    @ApiModelProperty("动态图片")
    private String trendsImage;

    /**
     * 动态内容
     */
    @ApiModelProperty("动态内容")
    private String trendsContent;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 审核内容
     */
    @ApiModelProperty("审核内容")
    private String auditContent;
 /**
     * 发布类型 1用户发布 2红娘发布 3官方活动管理端发布
     */
    @ApiModelProperty("发布类型 1用户发布 2红娘发布")
    private Integer releaseType;

    /**
     * 状态 0待审核 1审核通过 2审核不通过
     */
    @ApiModelProperty("状态 0待审核 1审核通过 2审核不通过")
    private Integer status;
    /**
     * 浏览量
     */
    @ApiModelProperty("浏览量")
    private Integer browseCount;

    /**
     * 视频地址
     */
    @ApiModelProperty("视频地址")
    private String videoUrl;

    /**
     * 用户资料id
     */
    @ApiModelProperty("用户资料id")
    private Long dataId;


    @TableField(exist = false)
    private UserData userData;


}
