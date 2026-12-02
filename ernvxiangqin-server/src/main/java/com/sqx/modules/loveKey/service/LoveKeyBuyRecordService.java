package com.sqx.modules.loveKey.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.entity.LoveKeyBuyRecord;

public interface LoveKeyBuyRecordService extends IService<LoveKeyBuyRecord> {

    Result pageInfo(Integer page, Integer limit, Long userId, Integer type);

    void saveRecord(Long userId, Integer num, Integer type, String remark);
}
