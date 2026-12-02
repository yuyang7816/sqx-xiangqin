package com.sqx.modules.fractionDetail.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.fractionDetail.entity.FractionDetail;
import com.sqx.modules.fractionDetail.dao.FractionDetailDao;
import com.sqx.modules.fractionDetail.service.IFractionDetailService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
 * 用户曝光值明细 服务实现类
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Service
public class FractionDetailServiceImpl extends ServiceImpl<FractionDetailDao, FractionDetail> implements IFractionDetailService {
    @Override
    public IPage<FractionDetail> getFractionDetailList(Integer page, Integer limit, FractionDetail fractionDetail) {
        Page<FractionDetail> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.selectPage(pages, new QueryWrapper<>(fractionDetail).orderByDesc("create_time"));
    }
}
