package com.sqx.modules.fast.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.fast.entity.FastAntifraud;

import java.util.List;

public interface FastAntifraudService extends IService<FastAntifraud> {

    List<FastAntifraud> listEnabled();

    IPage<FastAntifraud> pageList(Integer page, Integer limit, Integer status, String title);

    Result saveOrUpdateArticle(FastAntifraud article);

    Result deleteArticle(Long id);
}
