package com.sqx.modules.userFilter.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.userFilter.dao.UserFilterDao;
import com.sqx.modules.userFilter.entity.UserFilter;
import com.sqx.modules.userFilter.service.UserFilterService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 用户过滤 服务实现类
 * @author wuChang
 * @since 2024-04-22
 */
@Service
public class UserFilterServiceImp extends ServiceImpl<UserFilterDao, UserFilter> implements UserFilterService {


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result saveUserFilter(UserFilter userFilter) {
        UserFilter filter = baseMapper.selectOne(new QueryWrapper<UserFilter>().eq("user_id", userFilter.getUserId()).eq("filter_user_id", userFilter.getFilterUserId()));
        if (filter != null) {
            return Result.upStatus(baseMapper.deleteById(filter.getFilterId()));
        } else {
            userFilter.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(userFilter));
        }
    }

    @Override
    public IPage<UserFilter> getUserFilterList(Integer page, Integer limit, UserFilter userFilter) {
        Page<UserFilter> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getUserFilterList(pages, userFilter);
    }
}
