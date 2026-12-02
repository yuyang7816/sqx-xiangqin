package com.sqx.modules.userFilter.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.userFilter.entity.UserFilter;

/**
 * 用户过滤 服务类
 * @author wuChang
 * @since 2024-04-22
 */

public interface UserFilterService extends IService<UserFilter> {
    /**
     * 新增或修改用户过滤
     */
    Result saveUserFilter (UserFilter userFilter);

    /**
     * 获取改用户过滤列表
     */
    IPage<UserFilter> getUserFilterList(Integer page, Integer limit, UserFilter userFilter);
}
