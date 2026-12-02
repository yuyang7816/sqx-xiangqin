package com.sqx.modules.recommend.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.recommend.entity.SuperRecommend;
import org.apache.ibatis.annotations.Mapper;

/**
 * 超级推荐套餐
 */
@Mapper
public interface RecommendDao extends BaseMapper<SuperRecommend> {
}
