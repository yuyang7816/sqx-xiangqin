package com.sqx.modules.blacklist.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.blacklist.entity.Blacklist;

/**
 * 黑名单
 */
public interface BlacklistService extends IService<Blacklist> {

    /**
     * 加入/移出黑名单（已存在则删除，否则新增）
     */
    Result insertBlacklist(Long userId, Long byUserId);

    /**
     * 查询当前用户是否已拉黑指定用户
     */
    Blacklist selectBlacklistByUserId(Long userId, Long byUserId);

    /**
     * 我的黑名单分页列表
     */
    IPage<Blacklist> selectBlacklist(Long userId, Integer page, Integer limit);
}
