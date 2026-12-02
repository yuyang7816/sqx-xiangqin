package com.sqx.modules.screenMoney.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.screenMoney.entity.ScreenMoney;

/**
 * 价格筛选 服务类
 * @author wuChang
 * @since 2023-11-20
 */

public interface ScreenMoneyService extends IService<ScreenMoney> {
    /**
     * 新增或修改价格筛选
     */
    Result saveScreenMoney (ScreenMoney screenMoney);

    /**
     * 获取改价格筛选列表
     */
    IPage<ScreenMoney> getScreenMoneyList(Integer page, Integer limit, ScreenMoney screenMoney);
}
