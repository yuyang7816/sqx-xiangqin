package com.sqx.modules.loveKey.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 爱心钥匙展示配置（钥匙特权 / 安全通知）
 */
@Data
@TableName("love_key_show")
public class LoveKeyShow implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 1钥匙特权 2安全通知
     */
    @ApiModelProperty("类型：1钥匙特权 2安全通知")
    private Integer type;

    @ApiModelProperty("图标")
    private String img;

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("副标题/描述")
    private String content;

    @ApiModelProperty("排序")
    private String sort;
}
