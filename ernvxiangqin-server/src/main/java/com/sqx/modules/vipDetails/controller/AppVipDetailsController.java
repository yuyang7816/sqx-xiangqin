package com.sqx.modules.vipDetails.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.vipDetails.entity.VipDetails;
import com.sqx.modules.vipDetails.service.VipDetailsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 会员配置-用户端
 *
 * @author wuChang
 * @since 2023-09-22
 */
@Slf4j
@RestController
@Api(value = "会员配置-用户端", tags = {"会员配置-用户端"})
@RequestMapping("/app/vipDetails/")
public class AppVipDetailsController {
    @Autowired
    private VipDetailsService vipDetailsService;

    /**
     * 获取会员分类列表
     *
     * @param page  第几页
     * @param limit 多少条
     * @return
     */
    @ApiOperation("获取会员分类列表")
    @GetMapping("getVipDetailsList")
    public Result getVipDetailsList(Integer page, Integer limit, VipDetails vipDetails) {
        return Result.success().put("data", vipDetailsService.getVipDetailsList(page, limit, vipDetails));
    }

    /**
     * 用户购买会员
     *
     * @param id       关联id
     * @param classify 支付方式  0余额充值 1app  2微信小程序  3公众号支付 4支付宝APP支付 5支付宝H5支付
     * @return
     */
    @Login
    @ApiOperation("用户购买会员")
    @PostMapping("userBuyVip")
    public Result userBuyVip(@RequestAttribute("userId") Long userId, Long id, Integer classify) throws Exception {
        return vipDetailsService.userBuyVip(userId, id, classify);
    }
}


