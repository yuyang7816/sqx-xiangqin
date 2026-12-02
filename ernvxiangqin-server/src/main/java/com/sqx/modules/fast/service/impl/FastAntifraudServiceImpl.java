package com.sqx.modules.fast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.fast.dao.FastAntifraudDao;
import com.sqx.modules.fast.entity.FastAntifraud;
import com.sqx.modules.fast.service.FastAntifraudService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FastAntifraudServiceImpl extends ServiceImpl<FastAntifraudDao, FastAntifraud> implements FastAntifraudService {

    @Override
    public List<FastAntifraud> listEnabled() {
        return list(new QueryWrapper<FastAntifraud>()
                .eq("status", 1)
                .select("id", "title", "cover_url", "status", "sort", "create_time", "update_time")
                .orderByDesc("sort")
                .orderByDesc("id"));
    }

    @Override
    public IPage<FastAntifraud> pageList(Integer page, Integer limit, Integer status, String title) {
        Page<FastAntifraud> pages = new Page<>(page == null ? 1 : page, limit == null ? 10 : limit);
        return page(pages, new QueryWrapper<FastAntifraud>()
                .eq(status != null, "status", status)
                .like(StringUtils.isNotBlank(title), "title", title)
                .orderByDesc("sort")
                .orderByDesc("id"));
    }

    @Override
    public Result saveOrUpdateArticle(FastAntifraud article) {
        if (StringUtils.isBlank(article.getTitle())) {
            return Result.error("请输入标题");
        }
        LocalDateTime now = LocalDateTime.now();
        if (article.getSort() == null) {
            article.setSort(0);
        }
        if (article.getStatus() == null) {
            article.setStatus(1);
        }
        if (article.getId() == null) {
            article.setCreateTime(now);
            article.setUpdateTime(now);
            return Result.upStatus(baseMapper.insert(article));
        }
        article.setUpdateTime(now);
        return Result.upStatus(baseMapper.updateById(article));
    }

    @Override
    public Result deleteArticle(Long id) {
        return Result.upStatus(baseMapper.deleteById(id));
    }
}
