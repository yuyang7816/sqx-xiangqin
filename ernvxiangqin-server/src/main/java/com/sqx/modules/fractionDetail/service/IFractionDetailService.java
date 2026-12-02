package com.sqx.modules.fractionDetail.service;

import com.sqx.modules.fractionDetail.entity.FractionDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 用户曝光值明细 服务类
 * @author wuChang
 * @since 2023-09-26
 */

public interface IFractionDetailService extends IService<FractionDetail> {

    /**
     * 获取改用户曝光值明细列表
     */
    IPage<FractionDetail> getFractionDetailList(Integer page, Integer limit, FractionDetail fractionDetail);
}
