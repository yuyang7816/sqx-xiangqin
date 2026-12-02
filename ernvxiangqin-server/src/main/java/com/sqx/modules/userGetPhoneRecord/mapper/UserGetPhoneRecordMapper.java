package com.sqx.modules.userGetPhoneRecord.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.userGetPhoneRecord.entity.UserGetPhoneRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserGetPhoneRecordMapper extends BaseMapper<UserGetPhoneRecord> {

    IPage<UserGetPhoneRecord> getByPhoneList(Page<UserGetPhoneRecord> page,
                                               @Param("userId") Long userId,
                                               @Param("type") Integer type);
}
