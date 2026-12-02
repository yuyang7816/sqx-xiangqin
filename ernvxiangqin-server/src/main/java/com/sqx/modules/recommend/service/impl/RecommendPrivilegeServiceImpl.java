package com.sqx.modules.recommend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.recommend.dao.RecommendPrivilegeDao;
import com.sqx.modules.recommend.entity.RecommendPrivilege;
import com.sqx.modules.recommend.service.RecommendPrivilegeService;
import org.springframework.stereotype.Service;

/**
 * 超级推荐展示配置
 */
@Service
public class RecommendPrivilegeServiceImpl extends ServiceImpl<RecommendPrivilegeDao, RecommendPrivilege>
        implements RecommendPrivilegeService {

    @Override
    public Result saveInfo(RecommendPrivilege privilege) {
        if (privilege.getType() == null) {
            privilege.setType(1);
        }
        if (privilege.getId() != null) {
            return Result.upStatus(baseMapper.updateById(privilege));
        }
        return Result.upStatus(baseMapper.insert(privilege));
    }

    @Override
    public IPage<RecommendPrivilege> pageInfo(Integer page, Integer limit, Integer type) {
        Page<RecommendPrivilege> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        QueryWrapper<RecommendPrivilege> wrapper = new QueryWrapper<>();
        if (type != null) {
            wrapper.eq("type", type);
        }
        wrapper.orderByAsc("sort").orderByAsc("id");
        return baseMapper.selectPage(pages, wrapper);
    }

    @Override
    public Result deleteById(Integer id) {
        return removeById(id) ? Result.success() : Result.error();
    }
}
