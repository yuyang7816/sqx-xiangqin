package com.sqx.modules.vipDetails.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.vipDetails.entity.VipDetails;

public interface VipDetailsService extends IService<VipDetails> {


    IPage<VipDetails> getVipDetailsList(Integer page, Integer limit,VipDetails vipDetails);

    Result insetVipDetails(VipDetails vipDetails);

    Result updateVipDetails(VipDetails vipDetails);

    Result deleteVipDetails(Long id);

    Result userBuyVip(Long userId, Long id,Integer classify) throws Exception;





    Result buyVipCallback(Long userId, Long id, Integer classify);

    Result giveUserVip(Long userId, Integer num);

    Result cancelUserVip(Long userId);
}
