package com.sqx.modules.scFollow.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.scFollow.entity.ScFollow;
import com.sqx.modules.scFollow.dao.ScFollowDao;
import com.sqx.modules.scFollow.service.IScFollowService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

/**
 * 喜欢|关注 服务实现类
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Service
public class ScFollowServiceImpl extends ServiceImpl<ScFollowDao, ScFollow> implements IScFollowService {
    @Autowired
    private IUserDataService userDataService;
    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;

    @Override
    public Result saveScFollow(ScFollow scFollow) {
        int dayCount = baseMapper.getDayFollowCount(scFollow.getUserId(), scFollow.getType());
        //每个关注|喜欢增加多少曝光值
        int careScore;
        //每天用户关注|喜欢他人的有效次数(0为不限制次数)
        int validCount;
        //当天已关注|喜欢多少个
        if (scFollow.getType() == 1) {
            careScore = Integer.parseInt(commonInfoService.findOne(316).getValue());
            validCount = Integer.parseInt(commonInfoService.findOne(321).getValue());
        } else {
            careScore = Integer.parseInt(commonInfoService.findOne(317).getValue());
            validCount = Integer.parseInt(commonInfoService.findOne(322).getValue());
        }

        ScFollow follow = baseMapper.selectOne(new QueryWrapper<ScFollow>().eq("user_id", scFollow.getUserId()).eq("by_user_id", scFollow.getByUserId()).eq("type", scFollow.getType()));
        UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", scFollow.getByUserId()));
        //新增操作
        if (follow == null) {
            scFollow.setCreateTime(LocalDateTime.now());
            if (validCount == 0 || dayCount < validCount) {
                if (userData != null) {
                    if (scFollow.getType() == 1) {
                        //喜欢增加的曝光值
                        userDataService.updateUserDataFraction(userData.getDataId(), 1, careScore, null, 1);
                    } else {
                        //关注增加的曝光值
                        userDataService.updateUserDataFraction(userData.getDataId(), 1, careScore, null, 3);
                    }
                }
            }
            if (scFollow.getType() == 1) {
                baseMapper.insert(scFollow);
                return Result.success("关注成功");
            } else {
                baseMapper.insert(scFollow);
                return Result.success("喜欢成功");
            }
            //取消操作
        } else {
            if (userData != null) {
                if (scFollow.getType() == 1) {
                    //取消喜欢减少的曝光值
                    userDataService.updateUserDataFraction(userData.getDataId(), 2, careScore, null, 2);
                } else {
                    //取消关注减少的曝光值
                    userDataService.updateUserDataFraction(userData.getDataId(), 2, careScore, null, 4);
                }
            }
            baseMapper.deleteById(follow.getFollowId());
            if (scFollow.getType() == 1) {
                return Result.success("取消关注成功");
            } else {
                return Result.success("取消喜欢成功");
            }

        }
    }

    @Override
    public IPage<ScFollow> getScFollowMyList(Integer page, Integer limit, ScFollow scFollow) {
        Page<ScFollow> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<ScFollow> selectPage = baseMapper.getScFollowMyList(pages, scFollow);
        for (ScFollow record : selectPage.getRecords()) {
            attachUserData(record, scFollow.getByUserId() != null ? record.getUserId() : record.getByUserId());
        }
        return selectPage;
    }

    @Override
    public IPage<ScFollow> getMyScFollowList(Integer page, Integer limit, ScFollow scFollow) {
        Page<ScFollow> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<ScFollow> selectPage = baseMapper.getMyScFollowList(pages, scFollow);
        for (ScFollow record : selectPage.getRecords()) {
            attachUserData(record, scFollow.getByUserId() != null ? record.getUserId() : record.getByUserId());
        }
        return selectPage;
    }

    @Override
    public Integer myFollowCount(Long userId, Integer type, Integer likeType) {
        Integer count = baseMapper.myFollowCount(userId, type, likeType);
        return count == null ? 0 : count;
    }


    @Override
    public IPage<ScFollow> getScFollowList(Integer page, Integer limit, ScFollow scFollow) {
        Page<ScFollow> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<ScFollow> selectPage = baseMapper.getScFollowList(pages, scFollow);
        for (ScFollow record : selectPage.getRecords()) {
            attachUserData(record, scFollow.getByUserId() != null ? record.getUserId() : record.getByUserId());
        }
        return selectPage;
    }

    private void attachUserData(ScFollow record, Long profileUserId) {
        if (profileUserId == null) {
            return;
        }
        UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", profileUserId));
        if (userData == null) {
            return;
        }
        if (record.getAvatar() != null && !record.getAvatar().isEmpty()) {
            userData.setAvatar(record.getAvatar());
        } else {
            UserEntity user = userService.getOne(new QueryWrapper<UserEntity>()
                    .select("avatar")
                    .eq("user_id", profileUserId)
                    .last("limit 1"));
            if (user != null) {
                userData.setAvatar(user.getAvatar());
            }
        }
        record.setUserData(userData);
    }
}
