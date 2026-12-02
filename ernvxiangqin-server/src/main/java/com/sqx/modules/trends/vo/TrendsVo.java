package com.sqx.modules.trends.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trendsComment.entity.TrendsComment;
import com.sqx.modules.userData.entity.UserData;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class TrendsVo extends Trends implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 发布人昵称
     */
    private String userName;
    /**
     * 发布人头像
     */
    private String avatar;
    /**
     * 性别 1男 2女
     */
    private int sex;    /**
     * 性别 1男 2女
     */
    private Long dataId;
  /**
     * 年龄
     */
    private int age;
   /**
     * 点赞数
     */
    private int likeCount;
    /**
     * 是否已关注 0否 1是
     */
    private int isCare;
  /**
     * 是否已喜欢 0否 1是
     */
    private int isLike;
    /**
     * 评论数
     */
    private int commentsCount;
    /**
     * 评论列表
     */
    private List<TrendsComment> commentList;

    private UserData userData;

    /**
     * 官方活动信息流查询：运营发布(releaseType=3) + 历史官方账号动态
     */
    @TableField(exist = false)
    private Integer fastFeed;

    @TableField(exist = false)
    private Long officialUserId;

}
