package com.sqx.modules.loveKey.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.loveKey.service.LoveKeyBuyRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(value = "管理端-钥匙明细", tags = "管理端-钥匙明细")
@RestController
@RequestMapping("/admin/loveKeyBuyRecord")
public class AdminLoveKeyBuyRecordController {

    @Autowired
    private LoveKeyBuyRecordService loveKeyBuyRecordService;

    @ApiOperation("钥匙明细分页")
    @GetMapping("/page")
    public Result page(Integer page, Integer limit, Long userId, Integer type) {
        return loveKeyBuyRecordService.pageInfo(page, limit, userId, type);
    }
}
