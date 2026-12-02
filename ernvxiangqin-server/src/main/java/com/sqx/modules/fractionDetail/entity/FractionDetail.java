package com.sqx.modules.fractionDetail.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用户曝光值明细
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Data
@TableName("fraction_detail")
public class FractionDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 记录id
     */
    @ApiModelProperty("记录id")
    @TableId(value = "detail_id", type = IdType.AUTO)
    private Long detailId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 资料id
     */
    @ApiModelProperty("资料id")
    private Long dataId;

    /**
     * 修改类型 1增加 2减少
     */
    @ApiModelProperty("修改类型 1增加 2减少")
    private Integer type;

    /**
     * 操作类型 1关注 2取消关注 3喜欢 4取消喜欢 5发布动态 6删除动态 7浏览增加  8管理员增加 9管理员减少
     */
    @ApiModelProperty("操作类型 1关注 2取消关注 3喜欢 4取消喜欢 5发布动态 6删除动态 7浏览增加  8管理员增加 9管理员减少")
    private Integer classify;


    /**
     * 管理员昵称
     */
    @ApiModelProperty("管理员昵称")
    private String sysUserName;

    /**
     * 上次曝光值
     */
    @ApiModelProperty("上次曝光值")
    private Integer lastScore;

    /**
     * 修改数值
     */
    @ApiModelProperty("修改数值")
    private Integer updateScore;

    /**
     * 修改后的曝光值
     */
    @ApiModelProperty("修改后的曝光值")
    private Integer nextScore;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;


}
