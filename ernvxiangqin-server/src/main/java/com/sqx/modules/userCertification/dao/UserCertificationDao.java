package com.sqx.modules.userCertification.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.vo.UserCertificationVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-08
 */
@Mapper
public interface UserCertificationDao extends BaseMapper<UserCertification> {

    IPage<UserCertification> getUserCertificationList(@Param("pages") Page<UserCertification> pages, @Param("userCertification") UserCertification userCertification);

    Integer getCertificationCount(@Param("date") String date, @Param("type") Integer type);
}
