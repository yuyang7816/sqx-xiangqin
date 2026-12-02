package com.sqx.modules.fast.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.fast.entity.FastWitness;

import java.util.List;

public interface FastWitnessService extends IService<FastWitness> {

    List<FastWitness> listEnabled();

    IPage<FastWitness> pageList(Integer page, Integer limit, Integer status, String title);

    Result saveOrUpdateWitness(FastWitness witness);

    Result deleteWitness(Long id);
}
