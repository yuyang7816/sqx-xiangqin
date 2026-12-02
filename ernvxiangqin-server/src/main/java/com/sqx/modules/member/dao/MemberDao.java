package com.sqx.modules.member.dao;

import com.sqx.modules.member.entity.Member;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-12-21
 */
@Mapper
public interface MemberDao extends BaseMapper<Member> {

}
