package com.sqx.modules.matchActivity.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.matchActivity.vo.MatchActivityVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 活动 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2024-01-29
 */
@Mapper
public interface MatchActivityDao extends BaseMapper<MatchActivity> {

    IPage<MatchActivityVo> getMatchActivityList(@Param("pages") Page<MatchActivityVo> pages, @Param("matchActivity") MatchActivityVo matchActivity);

    MatchActivityVo getMatchActivityInfo(@Param("activityId") Long activityId, @Param("userId") Long userId);

    List<HashMap<String, Object>> getSignUserAvatar(@Param("activityId") Long activityId);

    IPage<MatchActivityVo> getMySignActivityList(@Param("pages") Page<MatchActivityVo> pages, @Param("matchActivity") MatchActivityVo matchActivity, @Param("userId") Long userId);

    IPage<MatchActivityVo> getAdminMatchActivityList(@Param("pages") Page<MatchActivityVo> pages, @Param("matchActivity") MatchActivityVo matchActivity);
}
