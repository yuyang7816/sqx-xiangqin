package com.sqx.modules.apply.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.apply.entity.Apply;

public interface ApplyService extends IService<Apply> {

    Result selectApplyByUserIdAndClassify(Long userId, Integer classify);

    Result insertApply(Long userId, Apply apply);

    Result selectApplyList(Integer page, Integer limit, String applyPhone, Integer status, Integer classify, String applyName);

    Result auditApply(Integer status, String ids, String content);
}
