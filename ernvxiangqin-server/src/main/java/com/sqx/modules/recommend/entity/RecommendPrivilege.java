package com.sqx.modules.recommend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 超级推荐展示配置（顶部权益 / 底部说明）
 *
 * @TableName recommend_privilege
 */
@Data
@TableName("recommend_privilege")
public class RecommendPrivilege implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 1顶部权益 2底部说明
     */
    @ApiModelProperty("类型：1顶部权益 2底部说明")
    private Integer type;

    @ApiModelProperty("图标")
    @TableField("privilege_img")
    private String privilegeImg;

    @ApiModelProperty("名称")
    @TableField("privilege_name")
    private String privilegeName;

    @ApiModelProperty("副标题/描述")
    @TableField("privilege_content")
    private String privilegeContent;

    @ApiModelProperty("排序")
    private Integer sort;
}
