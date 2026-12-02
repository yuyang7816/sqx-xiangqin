package com.sqx.modules.blacklist.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.blacklist.dao.BlacklistDao;
import com.sqx.modules.blacklist.entity.Blacklist;
import com.sqx.modules.blacklist.service.BlacklistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 黑名单
 */
@Service
public class BlacklistServiceImpl extends ServiceImpl<BlacklistDao, Blacklist> implements BlacklistService {

    @Autowired
    private UserService userService;

    @Override
    public Result insertBlacklist(Long userId, Long byUserId) {
        if (userId == null || byUserId == null) {
            return Result.error("参数错误");
        }
        if (userId.equals(byUserId)) {
            return Result.error("不能拉黑自己");
        }
        Blacklist exist = selectBlacklistByUserId(userId, byUserId);
        if (exist != null) {
            removeById(exist.getBlacklistId());
            return Result.success("已移出黑名单");
        }
        Blacklist blacklist = new Blacklist();
        blacklist.setUserId(userId);
        blacklist.setByUserId(byUserId);
        blacklist.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        save(blacklist);
        return Result.success("已加入黑名单");
    }

    @Override
    public Blacklist selectBlacklistByUserId(Long userId, Long byUserId) {
        if (userId == null || byUserId == null) {
            return null;
        }
        return getOne(new QueryWrapper<Blacklist>()
                .eq("user_id", userId)
                .eq("by_user_id", byUserId)
                .last("limit 1"));
    }

    @Override
    public IPage<Blacklist> selectBlacklist(Long userId, Integer page, Integer limit) {
        Page<Blacklist> pages = (page != null && limit != null)
                ? new Page<>(page, limit)
                : new Page<>();
        IPage<Blacklist> result = page(pages, new QueryWrapper<Blacklist>()
                .eq("user_id", userId)
                .orderByDesc("blacklist_id"));
        for (Blacklist row : result.getRecords()) {
            if (row.getByUserId() != null) {
                UserEntity user = userService.getOne(new QueryWrapper<UserEntity>()
                        .select("user_id", "user_name", "avatar", "phone", "sex")
                        .eq("user_id", row.getByUserId())
                        .last("limit 1"));
                row.setUser(user);
            }
        }
        return result;
    }
}
