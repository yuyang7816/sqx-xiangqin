package com.sqx.modules.preciseSearch.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.preciseSearch.vo.PreciseSearchQuery;
import com.sqx.modules.userData.entity.UserData;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PreciseSearchDao {
    IPage<UserData> search(@Param("pages") Page<UserData> pages, @Param("q") PreciseSearchQuery query);
}
