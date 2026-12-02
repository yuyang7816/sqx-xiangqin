package com.sqx.modules.recommend.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.recommend.entity.RecommendPrivilege;

/**
 * 超级推荐展示配置
 */
public interface RecommendPrivilegeService extends IService<RecommendPrivilege> {

    Result saveInfo(RecommendPrivilege privilege);

    IPage<RecommendPrivilege> pageInfo(Integer page, Integer limit, Integer type);

    Result deleteById(Integer id);
}
