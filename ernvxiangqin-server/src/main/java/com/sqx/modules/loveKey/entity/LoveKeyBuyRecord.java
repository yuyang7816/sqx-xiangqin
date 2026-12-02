package com.sqx.modules.loveKey.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 爱心钥匙变动明细
 */
@Data
@TableName("love_key_buy_record")
public class LoveKeyBuyRecord implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("变动数量")
    private Integer num;

    /**
     * 1增加 2减少
     */
    @ApiModelProperty("1增加 2减少")
    private Integer type;

    @ApiModelProperty("说明")
    private String remark;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
