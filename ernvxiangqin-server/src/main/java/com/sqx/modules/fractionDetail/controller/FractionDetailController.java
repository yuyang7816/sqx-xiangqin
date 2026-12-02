package com.sqx.modules.fractionDetail.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.fractionDetail.entity.FractionDetail;
import com.sqx.modules.fractionDetail.service.IFractionDetailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户曝光值明细-管理端
 *
 * @author wuChang
 * @since 2023-09-26
 */
@RestController
@Api(value = "用户曝光值明细-管理端", tags = {"用户曝光值明细-管理端"})
@RequestMapping("/admin/fractionDetail/")
public class FractionDetailController {
    @Autowired
    private IFractionDetailService iFractionDetailService;

    /**
     * 获取用户曝光值明细列表
     * @param page 第几页
     * @param limit 多少条
     * @param fractionDetail
     * @return
     */
    @ApiOperation("获取用户曝光值明细列表")
    @GetMapping(value = "getFractionDetailList")
    public Result getFractionDetailList(Integer page, Integer limit, FractionDetail fractionDetail) {

        return Result.success().put("data", iFractionDetailService.getFractionDetailList(page, limit, fractionDetail));
    }
}
