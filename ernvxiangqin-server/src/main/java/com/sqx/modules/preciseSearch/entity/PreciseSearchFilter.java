package com.sqx.modules.preciseSearch.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("precise_search_filter")
public class PreciseSearchFilter implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("展示名称")
    private String name;

    @ApiModelProperty("字段键")
    private String filterKey;

    @ApiModelProperty("range/multi/region/switch")
    private String filterType;

    @ApiModelProperty("main主区域 extra底部快捷项")
    private String section;

    @ApiModelProperty("单位")
    private String unit;

    @ApiModelProperty("范围最小值")
    private Integer rangeMin;

    @ApiModelProperty("范围最大值")
    private Integer rangeMax;

    @ApiModelProperty("排序，越小越靠前")
    private Integer sort;

    @ApiModelProperty("0停用 1启用")
    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private List<PreciseSearchOption> options;
}
