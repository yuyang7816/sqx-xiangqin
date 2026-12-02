package com.sqx.modules.preciseSearch.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.utils.Result;
import com.sqx.modules.preciseSearch.entity.PreciseSearchFilter;
import com.sqx.modules.preciseSearch.entity.PreciseSearchOption;
import com.sqx.modules.preciseSearch.vo.PreciseSearchQuery;
import com.sqx.modules.userData.entity.UserData;

import java.util.List;

public interface PreciseSearchService {
    List<PreciseSearchFilter> listForApp();

    List<PreciseSearchFilter> listForAdmin();

    Result saveFilter(PreciseSearchFilter filter);

    Result saveOption(PreciseSearchOption option);

    Result deleteOption(Long id);

    IPage<UserData> search(PreciseSearchQuery query);
}
