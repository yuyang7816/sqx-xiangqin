package com.sqx.modules.signMatchActivity.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.signMatchActivity.entity.SignMatchActivity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;

/**
 * <p>
 * 活动报名记录 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2024-01-29
 */
@Mapper
public interface SignMatchActivityDao extends BaseMapper<SignMatchActivity> {

    IPage<HashMap<String, String>> getActivityList(@Param("pages") Page<SignMatchActivity> pages, @Param("activityId") Long activityId);
}
