package com.sqx.modules.loveKey.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.entity.LoveKey;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【love_key(钥匙配置)】的数据库操作Service
* @createDate 2025-03-06 15:11:25
*/
public interface LoveKeyService extends IService<LoveKey> {

    Result saveInfo(LoveKey loveKey);

    Result updateInfo(LoveKey loveKey);

    Result delete(LoveKey loveKey);

    Result pageInfo(Integer page, Integer limit, LoveKey loveKey);

    Result listInfo();

    Result buyLoveKey(Long userId, Long id, Integer classify) throws Exception;

    Result buyLoveKeyCallback(Long userId, Long id, Integer classify);

    Result updateUserLoveKeyNum(Long userId, Integer type, Integer num);
}
