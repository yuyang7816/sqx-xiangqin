package com.sqx.modules.userRoleMatchmaker.vo;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.sqx.modules.userRoleMatchmaker.entity.UserRoleMatchmaker;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class UserRoleMatchmakerVo extends UserRoleMatchmaker implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 姓名和手机号搜索
     */
    private String searchKey;
    /**
     * 资料id
     */
    private Long dataId;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 真实姓名
     */
    private String realName;
     /**
     * 用户类型 0未认证 1已认证
     */
    private String userType;
    /**
     * 年龄
     */
    private Integer age;
    /**
     * 性别 1男 2女
     */
    private Integer sex;

    /**
     * 个人形象展示
     */
    private String userImg;
    /**
     * 用户手机号
     */
    private String userPhone;
    /**
     * 感情观
     */
    private String feelingAngle;

    /**
     * 用户所在地-省
     */
    @ApiModelProperty("所在地-省")
    private String locationProvince;

    /**
     * 用户所在地-市
     */
    @ApiModelProperty("所在地-市")
    private String locationCity;

    /**
     * 用户所在地-县
     */
    @ApiModelProperty("所在地-县")
    private String locationCounty;

    /**
     * 资料状态 0下架 1正常
     */
    public Integer dataStatus;
    /**
     * 红娘手机号
     */
    @ApiModelProperty("红娘手机号")
    private String matchPhone;
    /**
     * 所在地-县
     */
    @ApiModelProperty("红娘真实姓名")
    private String matchRealName;
}
