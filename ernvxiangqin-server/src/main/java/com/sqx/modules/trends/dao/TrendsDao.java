package com.sqx.modules.trends.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.trends.entity.Trends;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.trends.vo.TrendsVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 用户动态 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Mapper
public interface TrendsDao extends BaseMapper<Trends> {

    IPage<TrendsVo> getTrendsList(@Param("pages") Page<TrendsVo> pages, @Param("byUserId") Long byUserId, @Param("trendsVo") TrendsVo trendsVo);

    TrendsVo getTrendsInfo(@Param("byUserId") Long byUserId, @Param("trendsId") Long trendsId);

    int getDayTrendsCount(@Param("userId") Long userId);

    IPage<TrendsVo> getCareTrendsList(@Param("pages") Page<TrendsVo> pages, @Param("userId") Long userId);
}
