package com.sqx.modules.recommend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.recommend.entity.SuperRecommend;

/**
 * 超级推荐套餐
 */
public interface RecommendService extends IService<SuperRecommend> {

    Result saveInfo(SuperRecommend recommend);

    Result updateInfo(SuperRecommend recommend);

    Result delete(Integer id);

    Result pageInfo(Integer page, Integer limit);

    Result listInfo();

    /**
     * 购买强力推荐套餐
     *
     * @param classify 0余额 1app微信 2小程序 3公众号 4支付宝APP 5支付宝H5
     */
    Result buyRecommend(Long userId, Long id, Integer classify) throws Exception;

    /**
     * 支付成功回调
     */
    Result buyRecommendCallback(Long userId, Long id, Integer classify);
}
