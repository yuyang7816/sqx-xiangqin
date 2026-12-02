package com.sqx.modules.trends.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trends.service.ITrendsService;
import com.sqx.modules.trends.vo.TrendsVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户动态-管理端
 *
 * @author wuChang
 * @since 2023-09-26
 */
@RestController
@Api(value = "用户动态-管理端", tags = {"用户动态-管理端"})
@RequestMapping("/admin/trends/")
public class AdminTrendsController {
    @Autowired
    private ITrendsService iTrendsService;

    /**
     * 新增或修改用户动态
     * @param trends
     * @return
     */
    @ApiOperation("新增或修改用户动态")
    @PostMapping(value = "saveTrends")
    public Result saveTrends(Trends trends) {
        trends.setStatus(1);
        return iTrendsService.saveTrends(trends);
    }

    /**
     * 审核动态发布
     * @param status 状态 0待审核 1审核通过 2审核不通过
     * @param trendsId 动态id
     * @param auditContent 审核备注
     * @return
     */
    @ApiOperation("审核动态发布")
    @PostMapping(value = "examineTrends")
    public Result examineTrends(Integer status,Long trendsId,String auditContent) {
        return iTrendsService.examineTrends(status,trendsId,auditContent);
    }
    /**
     * 获取用户动态列表
     *
     * @param page   第几页
     * @param limit  多少条
     * @return
     */
    @ApiOperation("获取用户动态列表")
    @GetMapping(value = "getTrendsList")
    public Result getTrendsList(Integer page, Integer limit, TrendsVo trendsVo) {

        return Result.success().put("data", iTrendsService.getTrendsList(page, limit, null, trendsVo));
    }

    /**
     * 删除用户动态
     * @param trendsId 动态id
     * @return
     */
    @ApiOperation("删除用户动态")
    @GetMapping(value = "deleteTrends")
    public Result deleteTrends(Long trendsId) {
        return iTrendsService.deleteTrends(null, trendsId);
    }



}
