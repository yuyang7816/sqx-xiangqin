package com.sqx.modules.userData.vo;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelIgnore;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.userData.entity.UserData;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

/**
 * 用户资料
 *
 * @author wuChang
 * @since 2023-09-22
 */
@Data
@TableName("user_data")
public class MatcherUserDataVo extends UserData implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 红娘用户id
     */
    @ApiModelProperty("红娘用户id")
    private Long matcherUserId;
    /**
     * 手机号
     */
    @ApiModelProperty("手机号")
    private String phone;

    /**
     * 真实姓名
     */
    @ApiModelProperty("真实姓名")
    private String realName;

    /**
     * 证件号码
     */
    @ApiModelProperty("证件号码")
    private String idNumber;

    /**
     * 身份证正面图片
     */
    @ApiModelProperty("身份证正面图片")
    private String idCardFront;

    /**
     * 身份证反面图片
     */
    @ApiModelProperty("身份证反面图片")
    private String idCardVerso;


}
