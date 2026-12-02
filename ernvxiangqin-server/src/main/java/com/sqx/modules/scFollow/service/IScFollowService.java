package com.sqx.modules.scFollow.service;

import com.sqx.modules.scFollow.entity.ScFollow;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 喜欢|关注 服务类
 * @author wuChang
 * @since 2023-09-26
 */

public interface IScFollowService extends IService<ScFollow> {
    /**
     * 新增或修改喜欢|关注
     */
    Result saveScFollow (ScFollow scFollow);

    /**
     * 获取改喜欢|关注列表
     */
    IPage<ScFollow> getScFollowList(Integer page, Integer limit, ScFollow scFollow);
  /**
     * 获取改喜欢|关注列表
     */
    IPage<ScFollow> getScFollowMyList(Integer page, Integer limit, ScFollow scFollow);

    IPage<ScFollow> getMyScFollowList(Integer page, Integer limit, ScFollow scFollow);

    /**
     *
     * @param userId 用户id
     * @param type 1喜欢 2关注
     * @param likeType 1喜欢我的  2我喜欢的
     * @return
     */
    Integer myFollowCount(Long userId, Integer type, Integer likeType);
}
