package com.sqx.modules.userData.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelIgnore;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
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
public class UserData implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 信息id
     */
    @ApiModelProperty("信息id")
    @Excel(name = "编号", orderNum = "1")
    @TableId(value = "data_id", type = IdType.AUTO)
    private Long dataId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;
    /**
     * 红娘用户id
     */
    @ApiModelProperty("红娘用户id")
    private Long matcherUserId;
    /**
     * 红娘名称
     */
    @TableField(exist = false)
    @ApiModelProperty("红娘名称")
    private String matcherName;

    /**
     * 个人形象展示
     */
    @Excel(name = "个人形象展示", orderNum = "27")
    @ApiModelProperty("个人形象展示")
    private String userImg;

    /**
     * 真实姓名
     */
    @Excel(name = "真实姓名", orderNum = "2")
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("真实姓名")
    private String realName;

    /**
     * 性别 1男 2女
     */
    @Excel(name = "性别", replace = {"男_1", "女_2", "未设置_null"}, orderNum = "3")
    @ApiModelProperty("性别 1男 2女")
    private Integer sex;
    /**
     * 是否对外可见 0否 1是
     */
    @Excel(name = "是否对外可见", replace = {"否_0", "是_1"}, orderNum = "29")
    @ApiModelProperty("是否对外可见 0否 1是")
    private Integer isShow;
    /**
     * 年龄
     */
    @ApiModelProperty("年龄")
    private Integer age;
    /**
     * 发布类型 1用户发布 2红娘发布
     */
    @ApiModelProperty("发布类型 1用户发布 2红娘发布")
    private Integer releaseType;

    /**
     * 生日
     */
    @Excel(name = "生日", orderNum = "4", exportFormat = "yyyy-MM-dd")
    @ApiModelProperty("生日")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    /**
     * 身高
     */
    @Excel(name = "身高", orderNum = "6")
    @ApiModelProperty("身高")
    private String userHeight;

    /**
     * 体重
     */
    @Excel(name = "体重", orderNum = "7")
    @ApiModelProperty("体重")
    private String userWeight;

    /**
     * 学历
     */
    @Excel(name = "学历", orderNum = "8")
    @ApiModelProperty("学历")
    private String education;

    /**
     * 职业
     */
    @Excel(name = "职业", orderNum = "9")
    @ApiModelProperty("职业")
    private String career;

    /**
     * 公司名称
     */
    @Excel(name = "公司名称", orderNum = "10")
    @ApiModelProperty("公司名称")
    private String corporateName;

    /**
     * 家乡-省
     */
    @Excel(name = "家乡-省", orderNum = "11")
    @ApiModelProperty("家乡-省")
    private String homeProvince;

    /**
     * 家乡-市
     */
    @Excel(name = "家乡-市", orderNum = "12")
    @ApiModelProperty("家乡-市")
    private String homeCity;

    /**
     * 家乡-县
     */
    @Excel(name = "家乡-县", orderNum = "13")
    @ApiModelProperty("家乡-县")
    private String homeCounty;

    /**
     * 所在地-省
     */
    @Excel(name = "所在地-省", orderNum = "14")
    @ApiModelProperty("所在地-省")
    private String locationProvince;

    /**
     * 所在地-市
     */
    @Excel(name = "所在地-市", orderNum = "15")
    @ApiModelProperty("所在地-市")
    private String locationCity;

    /**
     * 所在地-县
     */
    @Excel(name = "所在地-县", orderNum = "16")
    @ApiModelProperty("所在地-县")
    private String locationCounty;

    /**
     * 月收入
     */
    @Excel(name = "月收入", orderNum = "17")
    @ApiModelProperty("月收入")
    private String income;

    /**
     * 婚姻状况 1未婚 2离异
     */
    @Excel(name = "婚姻状况", replace = {"未婚_1", "离异_2"}, orderNum = "24")
    @ApiModelProperty("婚姻状况 1未婚 2离异")
    private Integer marriageStatus;

    /**
     * 有无房产 1有 0无
     */
    @Excel(name = "婚姻状况", replace = {"有_1", "无_0"}, orderNum = "25")
    @ApiModelProperty("有无房产 1有 0无")
    private Integer hasHouse;

    /**
     * 购车情况 1有 0无
     */
    @Excel(name = "购车情况", replace = {"有_1", "无_0"}, orderNum = "26")
    @ApiModelProperty("购车情况 1有 0无")
    private Integer vehicle;

    /**
     * 兴趣爱好
     */
    @Excel(name = "兴趣爱好", orderNum = "18")
    @ApiModelProperty("兴趣爱好")
    private String interest;

    /**
     * 感情观
     */
    @Excel(name = "感情观", orderNum = "19")
    @ApiModelProperty("感情观")
    private String feelingAngle;

    /**
     * 关于我的
     */
    @Excel(name = "关于我的", orderNum = "20")
    @ApiModelProperty("关于我的")
    private String myIntro;
    /**
     * 心仪的TA
     */
    @Excel(name = "心仪的TA", orderNum = "21")
    @ApiModelProperty("心仪的TA")
    private String idealAspect;

    /**
     * 微信号
     */
    @ApiModelProperty("微信号")
    private String wxNumber;
    /**
     * 星座
     */
    @Excel(name = "星座", orderNum = "5")
    @ApiModelProperty("星座")
    private String starSign;

    /**
     * 创建时间
     */
    @Excel(name = "创建时间", orderNum = "28", format = "yyyy-MM-dd HH:mm:ss", width = 20)
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 资料状态 0下架 1正常
     */
    @Excel(name = "资料状态", replace = {"下架_0", "正常_1"}, orderNum = "29")
    @ApiModelProperty("资料状态 0下架 1正常")
    private Integer dataStatus;
    /**
     * 权重分数
     */
    @Excel(name = "曝光值", orderNum = "22")
    @ApiModelProperty("权重分数")
    private Integer fraction;


    /**
     * 账号是否存在 0否 1是
     */
    @ExcelIgnore
    @TableField(exist = false)
    @ApiModelProperty("账号是否存在 0否 1是")
    private Integer isLogout;
    /**
     * 是否已喜欢 0否 1是
     */
    @ExcelIgnore
    @TableField(exist = false)
    @ApiModelProperty("是否已喜欢 0否 1是")
    private Integer isLike;

    @TableField(exist = false)
    @ApiModelProperty("是否已获取联系方式 0否 1是")
    private Integer isGetPhone;

    @TableField(exist = false)
    @ApiModelProperty("是否已打招呼 0否 1是")
    private Integer isGreeted;

    @TableField(exist = false)
    @ApiModelProperty("收藏数（被收藏次数）")
    private Integer followNum;

    @TableField(exist = false)
    @ApiModelProperty("人气值")
    private Integer popNum;

    /**
     * 手机号
     */
    @TableField(exist = false)
    @ApiModelProperty("手机号")
    private String phone;

    /**
     * 用户昵称
     */
    @TableField(exist = false)
    @ApiModelProperty("用户昵称")
    private String userName;

    /**
     * 账号头像（tb_user.avatar）
     */
    @TableField(exist = false)
    @ApiModelProperty("账号头像")
    private String avatar;

    @ApiModelProperty("体型")
    private String somatotype;

    @ApiModelProperty("年收入")
    private String yearIncome;

    @ApiModelProperty("年龄要求")
    private String ageCond;

    @ApiModelProperty("身高要求")
    private String heightCond;

    @ApiModelProperty("婚姻状况要求")
    private String marriageCond;

    @ApiModelProperty("学历要求")
    private String educationCond;

    @ApiModelProperty("年收入要求")
    private String yearIncomeCond;

    @ApiModelProperty("居住地要求-省")
    private String locationProvinceCond;

    @ApiModelProperty("居住地要求-市")
    private String locationCityCond;

    @ApiModelProperty("居住地要求-县")
    private String locationCountyCond;

    @ApiModelProperty("房产要求")
    private String houseCond;

    @ApiModelProperty("购车要求")
    private String carCond;

    @ApiModelProperty("家长居住地-省")
    private String patriarchProvince;

    @ApiModelProperty("家长居住地-市")
    private String patriarchCity;

    @ApiModelProperty("家长居住地-县")
    private String patriarchCounty;

    @ApiModelProperty("父母年收入")
    private String patriarchYearIncome;

    @ApiModelProperty("父母学历")
    private String patriarchEdu;

    @ApiModelProperty("父亲职业")
    private String fatherCareer;

    @ApiModelProperty("母亲职业")
    private String montherCareer;
}
