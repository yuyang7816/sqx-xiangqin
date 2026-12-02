package com.sqx.modules.rechargeConfig.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 *
 * </p>
 *
 * @author wuchang
 * @since 2022-11-04
 */
@Data
public class RechargeConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 配置id
     */
    @TableId(value = "recharge_id", type = IdType.AUTO)
    private Long rechargeId;

    /**
     * 金额
     */
    private BigDecimal money;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 是否开启(0否 1是)
     */
    private Integer isEnable;


}
