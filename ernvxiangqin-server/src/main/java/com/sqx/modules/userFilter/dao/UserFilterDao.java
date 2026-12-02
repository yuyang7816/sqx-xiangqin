package com.sqx.modules.userFilter.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.userFilter.entity.UserFilter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 用户过滤 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2024-04-22
 */
@Mapper
public interface UserFilterDao extends BaseMapper<UserFilter> {

    IPage<UserFilter> getUserFilterList(@Param("pages") Page<UserFilter> pages, @Param("userFilter") UserFilter userFilter);
}
