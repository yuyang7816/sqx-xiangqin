package com.sqx.modules.userData.vo;

import com.sqx.modules.userData.entity.UserData;
import lombok.Data;

import java.io.Serializable;
@Data
public class UserDataVo extends UserData implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 最小年龄
     */
    private Integer minAge;
    /**
     *最大年龄
     */
    private Integer maxAge;
    /**
     *最小身高
     */
    private Double minUserHeight;
    /**
     *最大身高
     */
    private Double maxUserHeight;
    /**
     * 排序 1推荐 2附近
     */
    private Integer sortType;

    /**
     * 要排除的用户id
     */
    private Long excludeUserId;


    /**
     * 是否过滤不推荐的用户
     */
    private int isFilter;
}
