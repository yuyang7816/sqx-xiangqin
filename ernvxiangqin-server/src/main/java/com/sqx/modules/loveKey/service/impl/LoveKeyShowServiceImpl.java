package com.sqx.modules.loveKey.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.entity.LoveKeyShow;
import com.sqx.modules.loveKey.mapper.LoveKeyShowMapper;
import com.sqx.modules.loveKey.service.LoveKeyShowService;
import org.springframework.stereotype.Service;

/**
 * 爱心钥匙展示配置
 */
@Service
public class LoveKeyShowServiceImpl extends ServiceImpl<LoveKeyShowMapper, LoveKeyShow> implements LoveKeyShowService {

    @Override
    public Result saveInfo(LoveKeyShow loveKeyShow) {
        if (loveKeyShow.getId() != null) {
            return Result.upStatus(baseMapper.updateById(loveKeyShow));
        }
        return Result.upStatus(baseMapper.insert(loveKeyShow));
    }

    @Override
    public IPage<LoveKeyShow> pageInfo(Integer page, Integer limit, Integer type) {
        Page<LoveKeyShow> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        QueryWrapper<LoveKeyShow> wrapper = new QueryWrapper<>();
        if (type != null) {
            wrapper.eq("type", type);
        }
        wrapper.orderByAsc("sort");
        return baseMapper.selectPage(pages, wrapper);
    }

    @Override
    public Result deleteById(Long id) {
        return removeById(id) ? Result.success() : Result.error();
    }
}
