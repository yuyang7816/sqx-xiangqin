package com.sqx.modules.vipDetails.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("vip_details")
public class VipDetails implements Serializable {

    /**
     * id
     */
    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 月数
     */
    @ApiModelProperty("月数")
    private Integer vipMonthCount;

    /**
     * 会员价格
     */
    @ApiModelProperty("会员价格")
    private BigDecimal money;

    /**
     * 会员名称
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("会员名称")
    private String vipName;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 是否启用(1启用 0未启用)
     */
    @ApiModelProperty("是否启用(1启用 0未启用)")
    private Integer isEnable;

    /**
     * 增加手动曝光的次数
     */
    @ApiModelProperty("增加手动曝光的次数")
    private Integer addRecommendCount;

    /**
     * 增加打招呼的次数
     */
    @ApiModelProperty("增加打招呼的次数")
    private Integer addPhoneCount;
}
