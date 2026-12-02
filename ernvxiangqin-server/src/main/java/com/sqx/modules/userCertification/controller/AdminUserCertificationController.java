package com.sqx.modules.userCertification.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 实名认证-管理端
 *
 * @author wuChang
 * @since 2023-09-08
 */
@RestController
@Slf4j
@Api(value = "实名认证-管理端", tags = {"实名认证-管理端"})
@RequestMapping("/admin/userCertification/")
public class AdminUserCertificationController {
    @Autowired
    private IUserCertificationService iUserCertificationService;
    @Autowired
    private UserService userService;

    /**
     * 新增或修改实名认证
     *
     * @param userCertification 实名认证信息
     * @return
     */
    @ApiOperation("新增或修改实名认证")
    @PostMapping(value = "saveUserCertification")
    public Result saveUserCertification(UserCertification userCertification) {
        return iUserCertificationService.saveUserCertification(userCertification);
    }

    /**
     * 获取实名认证列表
     *
     * @param page              第几页
     * @param limit             多少条
     * @param userCertification 实名认证信息
     * @return
     */
    @ApiOperation("获取改实名认证列表")
    @GetMapping(value = "getUserCertificationList")
    public Result getUserCertificationList(Integer page, Integer limit, UserCertification userCertification) {
        return Result.success().put("data", iUserCertificationService.getUserCertificationList(page, limit, userCertification));
    }

    /**
     * 获取指定用户的实名认证信息
     *
     * @param userId 用户id
     */
    @ApiOperation("获取指定用户的实名认证信息")
    @GetMapping("getUserCertification")
    public Result getUserCertification(Long userId,Integer authType) {
        return Result.success().put("data", iUserCertificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", userId).eq("auth_type",authType)));
    }

    /**
     * 审核实名认证
     *
     * @param status   状态 0待审核 1审核通过 2审核未通过
     * @param id       实名认证id
     * @param remark   审核备注
     * @param isSubmit 是否允许提交0是 1否
     */
    @PostMapping("/auditorUserCertification")
    @ApiOperation("审核实名认证")
    public Result auditorUserCertification(Integer status, Long id, String remark, Integer isSubmit) {
        return iUserCertificationService.auditorUserCertification(status, id, remark, isSubmit);
    }

    /**
     * 修改实名认证(无需审核)
     *
     * @param userCertification 实名认证信息
     * @return
     */
    @PostMapping("/updateUserCertification")
    @ApiOperation("修改实名认证信息")
    public Result updateUserCertification(UserCertification userCertification) {
        return iUserCertificationService.updateById(userCertification) ? Result.success() : Result.error();
    }

    /**
     * 删除实名认证
     *
     * @param id 实名认证id
     * @return
     */
    @PostMapping("/deleteCertification")
    @ApiOperation("删除实名认证信息")
    public Result deleteCertification(Long id) {
        UserCertification certification = iUserCertificationService.getById(id);
        UserEntity userEntity = userService.getById(certification.getUserId());
        if (userEntity != null) {
            userEntity.setUserType(0);
            userService.updateById(userEntity);
        }
        return iUserCertificationService.removeById(id) ? Result.success() : Result.error();
    }

    @ApiOperation("设置用户为红娘")
    @PostMapping("setUserMatcher")
    public Result setUserMatcher(UserCertification userCertification) {
        return iUserCertificationService.setUserMatcher(userCertification);
    }
    @ApiOperation("取消红娘")
    @PostMapping("cancelUserMatcher")
    public Result cancelUserMatcher(Long id,Integer isDelete){
        return iUserCertificationService.cancelUserMatcher(id,isDelete);
    }
}
