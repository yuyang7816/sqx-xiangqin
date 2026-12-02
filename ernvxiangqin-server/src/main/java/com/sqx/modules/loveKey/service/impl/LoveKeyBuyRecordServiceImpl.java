package com.sqx.modules.loveKey.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.entity.LoveKeyBuyRecord;
import com.sqx.modules.loveKey.mapper.LoveKeyBuyRecordMapper;
import com.sqx.modules.loveKey.service.LoveKeyBuyRecordService;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class LoveKeyBuyRecordServiceImpl extends ServiceImpl<LoveKeyBuyRecordMapper, LoveKeyBuyRecord>
        implements LoveKeyBuyRecordService {

    @Override
    public Result pageInfo(Integer page, Integer limit, Long userId, Integer type) {
        Page<LoveKeyBuyRecord> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        QueryWrapper<LoveKeyBuyRecord> queryWrapper = new QueryWrapper<>();
        if (userId != null) {
            queryWrapper.eq("user_id", userId);
        }
        if (type != null) {
            queryWrapper.eq("type", type);
        }
        queryWrapper.orderByDesc("create_time");
        IPage<LoveKeyBuyRecord> result = this.page(pages, queryWrapper);
        return Result.success().put("data", result);
    }

    @Override
    public void saveRecord(Long userId, Integer num, Integer type, String remark) {
        if (userId == null || num == null || num <= 0 || type == null) {
            return;
        }
        LoveKeyBuyRecord record = new LoveKeyBuyRecord();
        record.setUserId(userId);
        record.setNum(num);
        record.setType(type);
        record.setRemark(remark);
        record.setCreateTime(new Date());
        this.save(record);
    }
}
