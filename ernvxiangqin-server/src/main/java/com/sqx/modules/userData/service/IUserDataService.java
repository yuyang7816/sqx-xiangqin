package com.sqx.modules.userData.service;

import com.sqx.modules.userData.entity.UserData;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.modules.userData.vo.MatcherUserDataVo;
import com.sqx.modules.userData.vo.UserDataVo;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

/**
 * 用户资料 服务类
 *
 * @author wuChang
 * @since 2023-09-22
 */

public interface IUserDataService extends IService<UserData> {
    /**
     * 新增或修改用户资料
     */
    Result saveUserData(UserData userData);

    /**
     * 管理端新增或修改用户资料（不校验用户实名状态）
     */
    Result adminSaveUserData(UserData userData);

    /**
     * 获取改用户资料列表
     */
    IPage<UserData> getUserDataList(Integer page, Integer limit, String startTime, String endTime, UserDataVo userData);

    Result buyRecommend(Long userId, Integer classify) throws Exception;

    Result recommendCallback(Long userId, BigDecimal money, Integer classify);

    UserData getUserDataInfo(Long userId, Long byUserId);

    /**
     * @param dataId   资料id
     * @param type     1增加 2减少
     * @param num      操作的数量
     * @param username 管理员操作时传管理员昵称
     * @param classify 操作类型 1关注 2取消关注 3喜欢 4取消喜欢 5发布动态 6删除动态 7浏览增加  8管理员增加 9管理员减少
     * @return
     */
    Result updateUserDataFraction(Long dataId, Integer type, int num, String username, Integer classify);

    IPage<UserData> getAppUserDataList(Integer page, Integer limit, UserDataVo userDataVo);

    /**
     * 首页今日优质推荐
     */
    List<UserData> getRandomUserDataList(Long userId, Integer limit);

    Result useRecommend(Long userId);


    IPage<UserData> getMatherDataList(Long userId, Integer page, Integer limit, UserDataVo userDataVo);

    Result matcherSaveUserData(MatcherUserDataVo matcherUserDataVo);

    HashMap<String,Object> getMatcherData(Long userId);
}
