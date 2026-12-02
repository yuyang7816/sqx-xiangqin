package com.sqx.modules.scBrowse.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.userData.entity.UserData;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("sc_browse")
public class ScBrowse implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 浏览记录id
     */
    @TableId(type = IdType.AUTO)
    private Long browseId;
    /**
     * 访问人id
     */
    private Long userId;
    /**
     * 被查看的用户id
     */
    private Long byUserId;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;


    @TableField(exist = false)
    private UserData userData;

    /** 访问人昵称 */
    @TableField(exist = false)
    private String userName;

    /** 被访问人昵称 */
    @TableField(exist = false)
    private String byUserName;

    /** 访问人手机号 */
    @TableField(exist = false)
    private String phone;

    /** 被访问人手机号 */
    @TableField(exist = false)
    private String byPhone;
}
