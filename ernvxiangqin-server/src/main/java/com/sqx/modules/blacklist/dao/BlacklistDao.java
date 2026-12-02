package com.sqx.modules.blacklist.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.blacklist.entity.Blacklist;
import org.apache.ibatis.annotations.Mapper;

/**
 * 黑名单
 */
@Mapper
public interface BlacklistDao extends BaseMapper<Blacklist> {
}
