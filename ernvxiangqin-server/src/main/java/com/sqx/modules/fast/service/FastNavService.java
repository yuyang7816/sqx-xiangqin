package com.sqx.modules.fast.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.fast.entity.FastNav;

import java.util.List;

public interface FastNavService extends IService<FastNav> {

    List<FastNav> listEnabled();

    IPage<FastNav> pageList(Integer page, Integer limit, Integer status, String name);

    Result saveOrUpdateNav(FastNav nav);

    Result deleteNav(Long id);
}
