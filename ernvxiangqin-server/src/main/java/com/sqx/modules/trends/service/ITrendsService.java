package com.sqx.modules.trends.service;

import com.sqx.modules.trends.entity.Trends;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.modules.trends.vo.TrendsVo;

/**
 * 用户动态 服务类
 * @author wuChang
 * @since 2023-09-26
 */

public interface ITrendsService extends IService<Trends> {
    /**
     * 新增或修改用户动态
     */
    Result saveTrends (Trends trends);

    /**
     * 获取改用户动态列表
     */
    IPage<TrendsVo> getTrendsList(Integer page, Integer limit, Long byUserId, TrendsVo trendsVo);

    Result deleteTrends(Long userId, Long trendsId);

    Result examineTrends(Integer status, Long trendsId, String auditContent);

    TrendsVo getTrendsInfo(Long byUserId, Long trendsId);

    IPage<TrendsVo> getCareTrendsList(Integer page, Integer limit, Long userId);
}
