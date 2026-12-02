package com.sqx.modules.scBrowse.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.scBrowse.entity.ScBrowse;

public interface ScBrowseService extends IService<ScBrowse> {

    /**
     * 我看过谁
     */
    IPage<ScBrowse> getMyBrowse(Long userId, Integer page, Integer limit);

    /**
     * 谁看过我
     */
    IPage<ScBrowse> getBrowseMe(Long userId, Integer page, Integer limit);

    /**
     * 管理端分页：type=1 TA看过谁；type=2 谁看过TA；支持昵称/手机号筛选（匹配访问人或被访问人）
     */
    IPage<ScBrowse> adminPage(String userName, String phone, Integer type, Integer page, Integer limit);

    /**
     * 管理端分页（兼容用户详情页按 userId 查询）
     */
    IPage<ScBrowse> adminPage(Long userId, String userName, String phone, Integer type, Integer page, Integer limit);

    int countBrowseMe(Long userId);

    Result addBrowse(Long userId, Long byUserId);

    Result deleteBrowse(Long userId, Long browseId);
}
