package com.sqx.modules.search.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("search")
public class Search implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 搜索id
     */
    @TableId(type = IdType.AUTO)
    private Long searchId;
    /**
     * 关键词
     */
    private String keyWord;
    /**
     * 用户
     */
    private Long userId;
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public Search() {
    }
}
