package com.sqx.modules.matchActivity.service;

import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.modules.matchActivity.vo.MatchActivityVo;

/**
 * 活动 服务类
 * @author wuChang
 * @since 2024-01-29
 */

public interface MatchActivityService extends IService<MatchActivity> {
    /**
     * 新增或修改活动
     */
    Result saveMatchActivity (MatchActivity matchActivity);

    /**
     * 获取改活动列表
     */
    IPage<MatchActivityVo> getMatchActivityList(Integer page, Integer limit, MatchActivityVo matchActivity);

    IPage<MatchActivityVo> getUserMatchActivityList(Integer page, Integer limit, Long userId, MatchActivityVo matchActivity);

    MatchActivityVo getMatchActivityInfo(Long activityId, Long userId);

    IPage<MatchActivityVo> getMySignActivityList(Long userId, Integer page, Integer limit, MatchActivityVo matchActivity);

    IPage<MatchActivityVo>  getAdminMatchActivityList(Integer page, Integer limit, MatchActivityVo matchActivity);

    Result matchCloseActivity(Long userId, Long activityId);
}
