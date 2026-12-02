package com.sqx.modules.loveKey.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.entity.LoveKeyShow;

/**
 * 爱心钥匙展示配置
 */
public interface LoveKeyShowService extends IService<LoveKeyShow> {

    Result saveInfo(LoveKeyShow loveKeyShow);

    IPage<LoveKeyShow> pageInfo(Integer page, Integer limit, Integer type);

    Result deleteById(Long id);
}
