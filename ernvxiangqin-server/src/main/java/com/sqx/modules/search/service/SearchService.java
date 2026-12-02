package com.sqx.modules.search.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.search.entity.Search;

import java.util.HashMap;
import java.util.List;

public interface SearchService extends IService<Search> {

    int insertSearch(Long userId,String keyWord);

    List<HashMap<String,String>> getHotKeyWord();
}
