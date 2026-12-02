package com.sqx.modules.fast.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.utils.Result;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trends.vo.TrendsVo;

public interface FastFeedService {

    /** common_info type=520 */
    Long getOfficialUserId();

    IPage<TrendsVo> listOfficialFeed(Integer page, Integer limit);

    IPage<TrendsVo> adminPage(Integer page, Integer limit, Integer status);

    Result saveOfficialFeed(Trends trends);

    /** 上架/下架：status 1上架 0下架 */
    Result updateShelfStatus(Long trendsId, Integer status);

    Result deleteOfficialFeed(Long trendsId);
}
