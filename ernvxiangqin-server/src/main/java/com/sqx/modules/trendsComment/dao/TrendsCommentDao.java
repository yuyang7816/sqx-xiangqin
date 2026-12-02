package com.sqx.modules.trendsComment.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.trendsComment.entity.TrendsComment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 动态评论 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Mapper
public interface TrendsCommentDao extends BaseMapper<TrendsComment> {

    List<TrendsComment> getTrendsCommentList(@Param("trendsId") Long trendsId);

    IPage<TrendsComment> getCommentList(@Param("pages") Page<TrendsComment> pages, @Param("trendsComment") TrendsComment trendsComment);
}
