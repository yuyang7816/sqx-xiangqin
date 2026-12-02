package com.sqx.modules.userRoleMatchmaker.service;

import com.sqx.modules.userData.vo.MatcherDataVo;
import com.sqx.modules.userRoleMatchmaker.entity.UserRoleMatchmaker;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.modules.userRoleMatchmaker.vo.UserRoleMatchmakerVo;

/**
 * 红娘接管用户表 服务类
 * @author wuChang
 * @since 2024-01-25
 */

public interface UserRoleMatchmakerService extends IService<UserRoleMatchmaker> {
    /**
     * 新增或修改红娘接管用户表
     */
    Result saveUserRoleMatchmaker (UserRoleMatchmaker userRoleMatchmaker);

    /**
     * 获取改红娘接管用户表列表
     */
    IPage<UserRoleMatchmakerVo> getUserRoleMatchmakerList(Integer page, Integer limit, UserRoleMatchmakerVo userRoleMatchmakerVo);

    Result deleteUserRoleMatchmakerById(Long userId, Long roleId);

    Result matchUpdateStatus(Long userId, Long roleId);

    IPage<MatcherDataVo> getAdminUserRoleMatchmakerList(Integer page, Integer limit,MatcherDataVo matcherDataVo);

    Result getMatchInfoByUserId(Long loginUserId, Long userId);

    IPage<UserRoleMatchmakerVo> getAllUserDataList(Integer page, Integer limit, Long loginUserId, String city);
}
