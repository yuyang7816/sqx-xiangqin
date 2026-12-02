package com.sqx.modules.userRoleMatchmaker.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.userData.vo.MatcherDataVo;
import com.sqx.modules.userRoleMatchmaker.entity.UserRoleMatchmaker;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.userRoleMatchmaker.vo.UserRoleMatchmakerVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 红娘接管用户表 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2024-01-25
 */
@Mapper
public interface UserRoleMatchmakerDao extends BaseMapper<UserRoleMatchmaker> {

    IPage<UserRoleMatchmakerVo> getUserRoleMatchmakerList(@Param("pages") Page<UserRoleMatchmakerVo> pages, @Param("userRoleMatchmakerVo") UserRoleMatchmakerVo userRoleMatchmakerVo);


    IPage<UserRoleMatchmakerVo> getAllUserDataList(@Param("pages") Page<UserRoleMatchmakerVo> pages, @Param("loginUserId") Long loginUserId, @Param("city") String city);

    IPage<MatcherDataVo> getAdminUserRoleMatchmakerList(@Param("pages") Page<MatcherDataVo> pages, @Param("matcherDataVo") MatcherDataVo matcherDataVo);
}
