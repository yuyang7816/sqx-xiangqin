package com.sqx.modules.userData.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.userData.entity.UserData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.userData.vo.UserDataVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 用户资料 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-22
 */
@Mapper
public interface UserDataDao extends BaseMapper<UserData> {

    IPage<UserData> getAppUserDataList(@Param("pages") Page<UserData> pages, @Param("userDataVo") UserDataVo userDataVo);

    List<UserData> getRandomUserDataList(@Param("excludeUserId") Long excludeUserId, @Param("sex") Integer sex, @Param("limit") Integer limit);

    UserData getUserDataInfo(@Param("userId") Long userId, @Param("byUserId") Long byUserId);

    IPage<UserData> getUserDataList(@Param("pages") Page<UserData> pages, @Param("startTime") String startTime, @Param("endTime") String endTime, @Param("userData") UserDataVo userData);

    IPage<UserData> getMatherDataList(@Param("pages") Page<UserData> pages,@Param("userId") Long userId,  @Param("takeProvince") String takeProvince, @Param("userDataVo") UserDataVo userDataVo);
}
