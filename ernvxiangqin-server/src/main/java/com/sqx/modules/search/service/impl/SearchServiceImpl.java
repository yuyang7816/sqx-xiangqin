package com.sqx.modules.search.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.search.dao.SearchDao;
import com.sqx.modules.search.entity.Search;
import com.sqx.modules.search.service.SearchService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Service
public class SearchServiceImpl extends ServiceImpl<SearchDao, Search> implements SearchService {

    @Override
    public int insertSearch(Long userId, String keyWord) {
        Search search = baseMapper.selectOne(new QueryWrapper<Search>().eq("user_id", userId).eq("title", keyWord));
        if (search == null) {
            search = new Search();
            search.setKeyWord(keyWord);
            search.setUserId(userId);
            search.setUpdateTime(LocalDateTime.now());
            return baseMapper.insert(search);
        } else {
            search.setUpdateTime(LocalDateTime.now());
            return baseMapper.updateById(search);
        }
    }

    @Override
    public List<HashMap<String,String>> getHotKeyWord() {

        return baseMapper.getHotKeyWord();


    }
}
