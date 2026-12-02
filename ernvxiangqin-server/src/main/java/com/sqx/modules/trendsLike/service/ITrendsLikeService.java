package com.sqx.modules.trendsLike.service;

import com.sqx.modules.trendsLike.entity.TrendsLike;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 动态点赞 服务类
 * @author wuChang
 * @since 2023-09-27
 */

public interface ITrendsLikeService extends IService<TrendsLike> {
    /**
     * 新增或修改动态点赞
     */
    Result saveTrendsLike (TrendsLike trendsLike);


}
