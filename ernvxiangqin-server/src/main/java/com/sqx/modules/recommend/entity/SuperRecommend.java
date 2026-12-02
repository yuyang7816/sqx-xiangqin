package com.sqx.modules.recommend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 超级推荐套餐配置
 *
 * @TableName super_recommend
 */
@TableName("super_recommend")
@Data
public class SuperRecommend implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 次数
     */
    @TableField("num")
    private Integer num;

    /**
     * 现价
     */
    @TableField("price")
    private BigDecimal price;

    /**
     * 原价
     */
    @TableField("original_price")
    private BigDecimal originalPrice;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
