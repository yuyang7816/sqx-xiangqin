package com.sqx.modules.apply.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.apply.entity.Apply;
import com.sqx.modules.apply.mapper.ApplyMapper;
import com.sqx.modules.apply.service.ApplyService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class ApplyServiceImpl extends ServiceImpl<ApplyMapper, Apply> implements ApplyService {

    @Override
    public Result selectApplyByUserIdAndClassify(Long userId, Integer classify) {
        if (userId == null || classify == null) {
            return Result.error("参数错误");
        }
        Apply apply = getOne(new QueryWrapper<Apply>()
                .eq("user_id", userId)
                .eq("classify", String.valueOf(classify))
                .orderByDesc("apply_id")
                .last("limit 1"));
        return Result.success().put("data", apply);
    }

    @Override
    public Result insertApply(Long userId, Apply apply) {
        if (apply == null || StringUtils.isBlank(apply.getApplyName()) || StringUtils.isBlank(apply.getApplyPhone())) {
            return Result.error("请填写完整信息");
        }
        apply.setUserId(userId);
        if (apply.getClassify() == null) {
            apply.setClassify("2");
        } else {
            apply.setClassify(String.valueOf(apply.getClassify()));
        }
        Apply existing = getOne(new QueryWrapper<Apply>()
                .eq("user_id", userId)
                .eq("classify", apply.getClassify())
                .orderByDesc("apply_id")
                .last("limit 1"));
        if (existing != null && existing.getStatus() != null && existing.getStatus() == 1) {
            return Result.error("申请审核中，请耐心等待");
        }
        apply.setStatus(1);
        apply.setAuditContent(null);
        apply.setCreateTime(new Date());
        if (existing != null) {
            apply.setApplyId(existing.getApplyId());
            updateById(apply);
        } else {
            save(apply);
        }
        return Result.success("提交成功");
    }

    @Override
    public Result selectApplyList(Integer page, Integer limit, String applyPhone, Integer status, Integer classify, String applyName) {
        Page<Apply> pages = new Page<>(page == null ? 1 : page, limit == null ? 10 : limit);
        QueryWrapper<Apply> wrapper = new QueryWrapper<>();
        if (StringUtils.isNotBlank(applyPhone)) {
            wrapper.like("apply_phone", applyPhone);
        }
        if (status != null) {
            wrapper.eq("status", status);
        }
        if (classify != null) {
            wrapper.eq("classify", String.valueOf(classify));
        }
        if (StringUtils.isNotBlank(applyName)) {
            wrapper.like("apply_name", applyName);
        }
        wrapper.orderByDesc("create_time");
        IPage<Apply> result = page(pages, wrapper);
        return Result.success().put("data", new PageUtils(result));
    }

    @Override
    public Result auditApply(Integer status, String ids, String content) {
        if (status == null || StringUtils.isBlank(ids)) {
            return Result.error("参数错误");
        }
        if (status == 3 && StringUtils.isBlank(content)) {
            return Result.error("请输入拒绝理由");
        }
        for (String idStr : ids.split(",")) {
            if (StringUtils.isBlank(idStr)) {
                continue;
            }
            Apply apply = new Apply();
            apply.setApplyId(Long.valueOf(idStr.trim()));
            apply.setStatus(status);
            apply.setAuditContent(content);
            updateById(apply);
        }
        return Result.success();
    }
}
