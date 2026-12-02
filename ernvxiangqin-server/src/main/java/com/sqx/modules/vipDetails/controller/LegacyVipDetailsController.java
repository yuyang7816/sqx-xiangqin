package com.sqx.modules.vipDetails.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.vipDetails.entity.VipDetails;
import com.sqx.modules.vipDetails.service.VipDetailsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "会员配置-兼容旧路径", tags = {"会员配置-兼容旧路径"})
@RequestMapping("/vipDetails")
public class LegacyVipDetailsController {

    @Autowired
    private VipDetailsService vipDetailsService;

    @ApiOperation("会员列表")
    @GetMapping("/selectVipDetailsList")
    public Result selectVipDetailsList(Integer page, Integer limit) {
        IPage<VipDetails> data = vipDetailsService.getVipDetailsList(page, limit, new VipDetails());
        return Result.success().put("data", new PageUtils(data));
    }

    @ApiOperation("新增会员")
    @PostMapping("/insertVipDetails")
    public Result insertVipDetails(@RequestBody VipDetails vipDetails) {
        return vipDetailsService.insetVipDetails(vipDetails);
    }

    @ApiOperation("修改会员")
    @PostMapping("/updateVipDetails")
    public Result updateVipDetails(@RequestBody VipDetails vipDetails) {
        return vipDetailsService.updateVipDetails(vipDetails);
    }

    @ApiOperation("删除会员")
    @PostMapping("/deleteVipDetails")
    public Result deleteVipDetails(Long id) {
        return vipDetailsService.deleteVipDetails(id);
    }
}
