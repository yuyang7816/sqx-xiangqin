package com.sqx.modules.userData.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.pay.entity.CashOut;
import com.sqx.modules.sys.entity.SysUserEntity;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import com.sqx.modules.userData.vo.MatcherUserDataVo;
import com.sqx.modules.userData.vo.UserDataVo;
import com.sqx.modules.utils.EasyPoi.ExcelUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 用户资料-管理端
 *
 * @author wuChang
 * @since 2023-09-22
 */
@RestController
@Slf4j
@Api(value = "用户资料-管理端", tags = {"用户资料-管理端"})
@RequestMapping("/admin/userData/")
public class AdminUserDataController {
    @Autowired
    private IUserDataService iUserDataService;

    /**
     * 新增或修改用户资料
     *
     * @param userData 用户资料
     * @return
     */
    @ApiOperation("新增或修改用户资料")
    @PostMapping(value = "saveUserData")
    public Result saveUserData(@RequestBody UserData userData) {
        userData.setReleaseType(1);
        return iUserDataService.adminSaveUserData(userData);
    }
    /**
     * 红娘新增或修改用户资料
     *
     * @param matcherUserDataVo
     * @return
     */
    @Login
    @ApiOperation("红娘新增或修改用户资料")
    @PostMapping(value = "matcherSaveUserData")
    public Result matcherSaveUserData( @RequestBody MatcherUserDataVo matcherUserDataVo) {
        return iUserDataService.matcherSaveUserData(matcherUserDataVo);
    }
    /**
     * 获取用户资料列表
     *
     * @param page  第几页
     * @param limit 多少条
     * @return
     */
    @ApiOperation("获取改用户资料列表")
    @GetMapping(value = "getUserDataList")
    public Result getUserDataList(Integer page, Integer limit, String startTime, String endTime, UserDataVo userData) {

        return Result.success().put("data", iUserDataService.getUserDataList(page, limit, startTime, endTime, userData));
    }

    @GetMapping("/exportExcel")
    public void exportExcel(UserDataVo userData, String startTime, String endTime, HttpServletResponse response) throws IOException {
        List<UserData> list = iUserDataService.getUserDataList(null, null, startTime, endTime, userData).getRecords();
        ExcelUtils.exportExcel(list, "用户资料统计表", "用户资料统计Sheet", UserData.class, "用户资料统计表", response);
    }

    /**
     * 获取改用户资料
     *
     * @param dataId 资料id
     * @return
     */
    @ApiOperation("获取改用户资料")
    @GetMapping(value = "getUserInfo")
    public Result getUserInfo(Long dataId) {
        return Result.success().put("data", iUserDataService.getById(dataId));
    }

    @ApiOperation("根据用户id获取用户资料")
    @GetMapping(value = "selectUserDataByUserId")
    public Result selectUserDataByUserId(Long userId) {
        UserData userData = iUserDataService.getOne(new QueryWrapper<UserData>().eq("user_id", userId));
        return Result.success().put("data", userData);
    }

    /**
     * 删除用户资料
     *
     * @param dataId 资料id
     * @return
     */
    @ApiOperation("删除用户资料")
    @PostMapping(value = "deleteUserData")
    public Result deleteUserData(Long dataId) {
        return iUserDataService.removeById(dataId) ? Result.success() : Result.error();
    }

    /**
     * 增加曝光值
     *
     * @param dataId 资料id
     * @return
     */
    @ApiOperation("增加曝光值")
    @PostMapping(value = "updateUserDataFraction")
    public Result updateUserDataFraction(Long dataId, Integer type, int num) {
        SysUserEntity sysUserEntity = (SysUserEntity) SecurityUtils.getSubject().getPrincipal();
        int classify;
        if (type == 1) {
            classify = 8;
        } else if (type == 2) {
            classify = 9;
        } else {
            return Result.error("加减参数错误");
        }
        return iUserDataService.updateUserDataFraction(dataId, type, num, sysUserEntity.getUsername(), classify);
    }
}
