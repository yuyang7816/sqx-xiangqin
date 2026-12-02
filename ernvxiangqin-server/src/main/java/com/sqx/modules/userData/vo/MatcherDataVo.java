package com.sqx.modules.userData.vo;

import com.sqx.modules.userData.entity.UserData;
import lombok.Data;

import java.io.Serializable;
@Data
public class MatcherDataVo extends UserData implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long roleId;

    /**
     * 最小年龄
     */
    private Integer minAge;
    /**
     *最大年龄
     */
    private Integer maxAge;

}
