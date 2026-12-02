package com.sqx.modules.fast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.fast.dao.FastNavDao;
import com.sqx.modules.fast.entity.FastNav;
import com.sqx.modules.fast.service.FastNavService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FastNavServiceImpl extends ServiceImpl<FastNavDao, FastNav> implements FastNavService {

    @Override
    public List<FastNav> listEnabled() {
        return list(new QueryWrapper<FastNav>().eq("status", 1).orderByDesc("sort").orderByDesc("id"));
    }

    @Override
    public IPage<FastNav> pageList(Integer page, Integer limit, Integer status, String name) {
        Page<FastNav> pages = new Page<>(page == null ? 1 : page, limit == null ? 10 : limit);
        return page(pages, new QueryWrapper<FastNav>()
                .eq(status != null, "status", status)
                .like(StringUtils.isNotBlank(name), "name", name)
                .orderByDesc("sort")
                .orderByDesc("id"));
    }

    @Override
    public Result saveOrUpdateNav(FastNav nav) {
        if (StringUtils.isBlank(nav.getName())) {
            return Result.error("请输入入口名称");
        }
        if (StringUtils.isBlank(nav.getLinkUrl())) {
            return Result.error("请输入跳转路径");
        }
        LocalDateTime now = LocalDateTime.now();
        if (nav.getSort() == null) {
            nav.setSort(0);
        }
        if (nav.getStatus() == null) {
            nav.setStatus(1);
        }
        if (nav.getId() == null) {
            nav.setCreateTime(now);
            nav.setUpdateTime(now);
            return Result.upStatus(baseMapper.insert(nav));
        }
        nav.setUpdateTime(now);
        return Result.upStatus(baseMapper.updateById(nav));
    }

    @Override
    public Result deleteNav(Long id) {
        return Result.upStatus(baseMapper.deleteById(id));
    }
}
