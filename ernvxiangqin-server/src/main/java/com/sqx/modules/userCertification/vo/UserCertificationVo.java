package com.sqx.modules.userCertification.vo;

import com.sqx.modules.userCertification.entity.UserCertification;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class UserCertificationVo extends UserCertification implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 科室名称
     */
    private String departmentName;
    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 医院等级
     */
    private String hospitalLevel;
    /**
     * 评分
     */
    private Double finalScore;
    /**
     * 服务人数
     */
    private int serviceCount;
    /**
     * 接单状态:0下线 1上线
     */
    private int shopState;
    /**
     * 全部最低价格
     */
    private BigDecimal minMoney;
    /**
     * 最低价格id
     */
    private Long serviceId;

    /**
     * 图文最低价格
     */
    private BigDecimal imageMinMoney;
    /**
     * 电话最低价格
     */
    private BigDecimal phoneMinMoney;


}
