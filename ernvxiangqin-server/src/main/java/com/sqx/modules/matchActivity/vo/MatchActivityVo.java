package com.sqx.modules.matchActivity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

@Data
public class MatchActivityVo extends MatchActivity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 报名人数
     */
    private Integer signCount;

    /**
     * 报名人信息
     */
    private List<HashMap<String, Object>> signUserList;

    /**
     * 是否已报名
     */
    private Integer isSign;
    /**
     * 红娘手机号
     */
    private String phone;
    /**
     * 红娘头像
     */
    private String avatar;

    /**
     * 红娘真实姓名
     */
    private String realName;

}
