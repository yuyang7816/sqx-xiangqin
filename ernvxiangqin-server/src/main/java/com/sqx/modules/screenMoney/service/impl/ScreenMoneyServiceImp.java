package com.sqx.modules.screenMoney.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.screenMoney.dao.ScreenMoneyDao;
import com.sqx.modules.screenMoney.entity.ScreenMoney;
import com.sqx.modules.screenMoney.service.ScreenMoneyService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 价格筛选 服务实现类
 * @author wuChang
 * @since 2023-11-20
 */
@Service
public class ScreenMoneyServiceImp extends ServiceImpl<ScreenMoneyDao, ScreenMoney> implements ScreenMoneyService {


    @Override
    public Result saveScreenMoney(ScreenMoney screenMoney) {
        if (screenMoney.getScreenId() != null) {
            return Result.upStatus(baseMapper.updateById(screenMoney));
        } else {
            screenMoney.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(screenMoney));
        }
    }

    @Override
    public IPage<ScreenMoney> getScreenMoneyList(Integer page, Integer limit, ScreenMoney screenMoney) {
        Page<ScreenMoney> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.selectPage(pages, new QueryWrapper<>(screenMoney).orderByAsc("sort"));
    }
}
