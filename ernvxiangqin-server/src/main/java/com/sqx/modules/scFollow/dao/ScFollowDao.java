package com.sqx.modules.scFollow.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.scFollow.entity.ScFollow;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 喜欢|关注 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Mapper
public interface ScFollowDao extends BaseMapper<ScFollow> {

    int getDayFollowCount(@Param("userId") Long userId, @Param("type") Integer type);

    IPage<ScFollow> getScFollowList(@Param("pages") Page<ScFollow> pages, @Param("scFollow") ScFollow scFollow);

    IPage<ScFollow> getScFollowMyList(@Param("pages") Page<ScFollow> pages, @Param("scFollow") ScFollow scFollow);

    IPage<ScFollow> getMyScFollowList(@Param("pages") Page<ScFollow> pages, @Param("scFollow") ScFollow scFollow);

    Integer myFollowCount(@Param("userId") Long userId, @Param("type") Integer type, @Param("likeType") Integer likeType);
}
