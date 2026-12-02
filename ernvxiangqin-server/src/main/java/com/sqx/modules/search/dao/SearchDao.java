package com.sqx.modules.search.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.search.entity.Search;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface SearchDao extends BaseMapper<Search> {
    List<HashMap<String,String>> getHotKeyWord();
}
