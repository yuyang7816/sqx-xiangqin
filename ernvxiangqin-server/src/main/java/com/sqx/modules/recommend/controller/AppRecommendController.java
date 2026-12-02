package com.sqx.modules.recommend.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.recommend.service.RecommendService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 强力推荐-用户端
 */
@RestController
@Api(value = "强力推荐-用户端", tags = {"强力推荐-用户端"})
@RequestMapping("/app/recommend")
public class AppRecommendController {

    @Autowired
    private RecommendService recommendService;

    @ApiOperation("推荐套餐列表")
    @GetMapping("/list")
    public Result list() {
        return recommendService.listInfo();
    }

    /**
     * @param classify 0余额 1app微信 2小程序 3公众号 4支付宝APP 5支付宝H5
     * @param id       套餐id
     */
    @Login
    @ApiOperation("购买强力推荐")
    @PostMapping("/buyRecommend")
    public Result buyRecommend(@RequestAttribute("userId") Long userId, Long id, Integer classify) throws Exception {
        return recommendService.buyRecommend(userId, id, classify);
    }
}
