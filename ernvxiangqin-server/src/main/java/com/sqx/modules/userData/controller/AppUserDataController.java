package com.sqx.modules.userData.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import com.sqx.modules.userGetPhoneRecord.service.UserGetPhoneRecordService;
import com.sqx.modules.userData.vo.MatcherUserDataVo;
import com.sqx.modules.userData.vo.UserDataVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户资料-用户端
 *
 * @author wuChang
 * @since 2023-09-22
 */
@Slf4j
@RestController
@Api(value = "用户资料-用户端", tags = {"用户资料-用户端"})
@RequestMapping("/app/userData/")
public class AppUserDataController {
    @Autowired
    private IUserDataService iUserDataService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserGetPhoneRecordService userGetPhoneRecordService;


    /**
     * 新增或修改用户资料
     *
     * @param userData 用户资料
     * @return
     */
    @Login
    @ApiOperation("新增或修改用户资料")
    @PostMapping(value = "saveUserData")
    public Result saveUserData(@RequestAttribute("userId") Long userId, @RequestBody UserData userData) {
        userData.setUserId(userId);
        userData.setDataStatus(1);
        userData.setReleaseType(1);
        return iUserDataService.saveUserData(userData);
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
    public Result matcherSaveUserData(@RequestAttribute("userId") Long matcherUserId, @RequestBody MatcherUserDataVo matcherUserDataVo) {
        matcherUserDataVo.setMatcherUserId(matcherUserId);
        return iUserDataService.matcherSaveUserData(matcherUserDataVo);
    }
    /**
     * 获取用户资料列表
     *
     * @param page  第几页
     * @param limit 多少条
     * @return
     */
    @ApiOperation("获取用户资料列表")
    @GetMapping(value = "getAppUserDataList")
    public Result getAppUserDataList(Integer page, Integer limit, UserDataVo userDataVo) {
        userDataVo.setDataStatus(1);
        return Result.success().put("data", iUserDataService.getAppUserDataList(page, limit, userDataVo));
    }

    /**
     * 首页今日优质推荐（随机）
     *
     * @param userId 当前用户id（可空，用于排除自己并按异性筛选）
     * @param limit  条数，默认2
     */
    @ApiOperation("获取首页随机推荐资料")
    @GetMapping(value = "getRandomUserDataList")
    public Result getRandomUserDataList(Long userId, Integer limit) {
        return Result.success().put("data", iUserDataService.getRandomUserDataList(userId, limit));
    }

    /**
     * 获取用户资料详情
     * @param userId 要查看的用户id
     * @param byUserId 当前登录人id
     * @return
     */
    @ApiOperation("获取用户资料详情")
    @GetMapping(value = "getUserDataInfo")
    public Result getUserDataInfo(Long userId, Long byUserId) {
        return Result.success().put("data", iUserDataService.getUserDataInfo(userId, byUserId));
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
     * 强力推荐
     *
     * @param classify 0余额 1app  2微信小程序  3公众号支付 4支付宝APP支付 5支付宝H5支付
     * @return
     */
    @Login
    @ApiOperation("购买强力推荐次数")
    @PostMapping(value = "buyRecommend")
    public Result buyRecommend(@RequestAttribute("userId") Long userId, Integer classify) throws Exception {
        return iUserDataService.buyRecommend(userId, classify);
    }
    @Login
    @ApiOperation("使用强力推荐次数")
    @PostMapping(value = "useRecommend")
    public Result useRecommend(@RequestAttribute("userId") Long userId){
        return iUserDataService.useRecommend(userId);
    }
    @Login
    @ApiOperation("获取可接管用户列表")
    @GetMapping(value = "getMatherDataList")
    public Result getMatherDataList(@RequestAttribute("userId") Long userId,Integer page,Integer limit,UserDataVo userDataVo){
        return Result.success().put("data", iUserDataService.getMatherDataList(userId,page,limit,userDataVo));
    }

    @Login
    @ApiOperation("使用打招呼次数")
    @GetMapping(value = "updateUserMsgNum")
    public Result updateUserMsgNum(@RequestAttribute("userId") Long userId, Long byUserId) {
        return userService.useMsgNum(userId, byUserId);
    }

    @Login
    @ApiOperation("使用钥匙获取联系方式")
    @PostMapping(value = "useGetPhone")
    public Result useGetPhone(@RequestAttribute("userId") Long userId, Long dataId) {
        return userGetPhoneRecordService.useGetPhone(userId, dataId);
    }

}
