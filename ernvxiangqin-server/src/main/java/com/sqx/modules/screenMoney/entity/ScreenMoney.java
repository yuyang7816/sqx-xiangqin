package com.sqx.modules.screenMoney.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 *
 * 范围筛选
 *
 * @author wuChang
 * @since 2023-11-20
 */
@Data
@TableName("screen_money")
public class ScreenMoney implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 筛选id
     */
    @ApiModelProperty("筛选id")
    @TableId(value = "screen_id", type = IdType.AUTO)
    private Long screenId;

    /**
     * 1价格筛选 2户型筛选
     */
    @ApiModelProperty("1价格筛选 2户型筛选 3面积筛选")
    private Integer type;
    /**
     * 最小值
     */
    @ApiModelProperty("最小值")
    private Integer minMoney;

    /**
     * 最大值
     */
    @ApiModelProperty("最大值")
    private Integer maxMoney;

    /**
     * 排序
     */
    @ApiModelProperty("排序")
    private Integer sort;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;


}
