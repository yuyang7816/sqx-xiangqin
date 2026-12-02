package com.sqx.modules.userGetPhoneRecord.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.userGetPhoneRecord.entity.UserGetPhoneRecord;

public interface UserGetPhoneRecordService extends IService<UserGetPhoneRecord> {

    Result useGetPhone(Long userId, Long dataId);

    Result getPostPushPhone(Long userId, Long targetUserId);

    Result buyPhone(Long userId, Long dataId, Integer classify) throws Exception;

    Result buyPhoneCallback(Long userId, Long dataId, Integer classify);

    Result getByPhoneList(Integer page, Integer limit, Long userId, Integer type);
}
