package com.sqx.modules.userCertification.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.userCertification.entity.UserCertification;

/**
 * 实名认证 服务类
 * @author wuChang
 * @since 2023-09-08
 */

public interface IUserCertificationService extends IService<UserCertification> {
    /**
     * 新增或修改实名认证
     */
    Result saveUserCertification (UserCertification userCertification);

    /**
     * 获取改实名认证列表
     */
    IPage<UserCertification> getUserCertificationList(Integer page, Integer limit, UserCertification userCertification);

    Result auditorUserCertification(Integer status, Long id, String remark, Integer isSubmit);

    Integer getCertificationCount(String date, Integer type);

    Result setUserMatcher(UserCertification userCertification);

    Result cancelUserMatcher(Long id, Integer isDelete);
}
