package com.sqx.modules.vipDetails.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.vipDetails.entity.VipDetails;
import com.sqx.modules.vipDetails.service.VipDetailsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
/**
 * 会员配置-管理端
 *
 * @author wuChang
 * @since 2023-09-22
 */
@Slf4j
@RestController
@Api(value = "会员配置-管理端", tags = {"会员配置-管理端"})
@RequestMapping("/admin/vipDetails/")
public class VipDetailsController {

    @Autowired
    private VipDetailsService vipDetailsService;

    /**
     * 获取会员分类列表
     * @param page 第几页
     * @param limit 多少条
     * @param vipDetails 会员信息
     * @return
     */
    @ApiOperation("获取会员分类列表")
    @GetMapping("getVipDetailsList")
    public Result getVipDetailsList(Integer page, Integer limit,VipDetails vipDetails) {
        return Result.success().put("data", vipDetailsService.getVipDetailsList(page, limit,vipDetails));
    }

    /**
     * 新增会员分类
     * @param vipDetails
     * @return
     */
    @ApiOperation("新增会员分类")
    @PostMapping("insetVipDetails")
    public Result insetVipDetails(@RequestBody VipDetails vipDetails) {
        return vipDetailsService.insetVipDetails(vipDetails);
    }

    /**
     * 修改会员分类
     * @param vipDetails
     * @return
     */
    @ApiOperation("修改会员分类")
    @PostMapping("updateVipDetails")
    public Result updateVipDetails(@RequestBody VipDetails vipDetails) {
        return vipDetailsService.updateVipDetails(vipDetails);
    }
    /**
     * 删除会员分类
     * @param id 会会员id
     * @return
     */
    @ApiOperation("删除会员分类")
    @GetMapping("deleteVipDetails")
    public Result deleteVipDetails(Long id) {
        return vipDetailsService.deleteVipDetails(id);
    }
    @ApiOperation("赠送用户会员")
    @PostMapping("giveUserVip")
    public Result giveUserVip(Long userId, Integer num) {
        return vipDetailsService.giveUserVip(userId, num);
    }

    @ApiOperation("取消用户会员")
    @PostMapping("cancelUserVip")
    public Result cancelUserVip(Long userId) {
        return vipDetailsService.cancelUserVip(userId);
    }
}
