package com.sqx.modules.trendsComment.service;

import com.sqx.modules.trendsComment.entity.TrendsComment;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 动态评论 服务类
 * @author wuChang
 * @since 2023-09-26
 */

public interface ITrendsCommentService extends IService<TrendsComment> {
    /**
     * 新增或修改动态评论
     */
    Result saveTrendsComment (TrendsComment trendsComment);


    IPage<TrendsComment> getCommentList(Integer page, Integer limit, TrendsComment trendsComment);
}
