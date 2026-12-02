package com.sqx.modules.fast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.fast.dao.FastWitnessDao;
import com.sqx.modules.fast.entity.FastWitness;
import com.sqx.modules.fast.service.FastWitnessService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FastWitnessServiceImpl extends ServiceImpl<FastWitnessDao, FastWitness> implements FastWitnessService {

    @Override
    public List<FastWitness> listEnabled() {
        return list(new QueryWrapper<FastWitness>().eq("status", 1).orderByDesc("sort").orderByDesc("id"));
    }

    @Override
    public IPage<FastWitness> pageList(Integer page, Integer limit, Integer status, String title) {
        Page<FastWitness> pages = new Page<>(page == null ? 1 : page, limit == null ? 10 : limit);
        return page(pages, new QueryWrapper<FastWitness>()
                .eq(status != null, "status", status)
                .like(StringUtils.isNotBlank(title), "title", title)
                .orderByDesc("sort")
                .orderByDesc("id"));
    }

    @Override
    public Result saveOrUpdateWitness(FastWitness witness) {
        if (StringUtils.isBlank(witness.getTitle())) {
            return Result.error("请输入标题");
        }
        LocalDateTime now = LocalDateTime.now();
        if (witness.getSort() == null) {
            witness.setSort(0);
        }
        if (witness.getStatus() == null) {
            witness.setStatus(1);
        }
        if (witness.getId() == null) {
            witness.setCreateTime(now);
            witness.setUpdateTime(now);
            return Result.upStatus(baseMapper.insert(witness));
        }
        witness.setUpdateTime(now);
        return Result.upStatus(baseMapper.updateById(witness));
    }

    @Override
    public Result deleteWitness(Long id) {
        return Result.upStatus(baseMapper.deleteById(id));
    }
}
