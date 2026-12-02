package com.sqx.modules.risk.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.risk.entity.Risk;
import com.sqx.modules.risk.mapper.RiskMapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@Api(value = "风控-用户端", tags = {"风控-用户端"})
@RequestMapping("/app/risk")
public class AppRiskController {

    @Autowired
    private RiskMapper riskMapper;

    @Login
    @ApiOperation("上报风险内容")
    @PostMapping("/insertRisk")
    public Result insertRisk(@RequestAttribute("userId") Long userId, Integer riskType, String content) {
        if (riskType == null || StringUtils.isBlank(content)) {
            return Result.error("参数错误");
        }
        Risk risk = new Risk();
        risk.setUserId(userId);
        risk.setRiskType(riskType);
        risk.setContent(content);
        risk.setCreateTime(new Date());
        riskMapper.insert(risk);
        return Result.success();
    }
}
