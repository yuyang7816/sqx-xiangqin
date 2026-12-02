package com.sqx.modules.apply.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("apply")
public class Apply implements Serializable {

    @TableId(value = "apply_id", type = IdType.AUTO)
    private Long applyId;

    private String applyName;

    private String applyPhone;

    private String applyAge;

    private String applyContent;

    @ApiModelProperty("1推广员 2代理商")
    private String classify;

    private Long userId;

    @ApiModelProperty("1待审核 2通过 3拒绝")
    private Integer status;

    private String auditContent;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
