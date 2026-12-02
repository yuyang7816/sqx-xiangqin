package com.sqx.modules.matchActivity.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.sqx.modules.matchActivity.dao.MatchActivityDao;
import com.sqx.modules.matchActivity.service.MatchActivityService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.matchActivity.vo.MatchActivityVo;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import com.sqx.modules.userData.service.IUserDataService;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 活动 服务实现类
 * @author wuChang
 * @since 2024-01-29
 */
@Service
public class MatchActivityServiceImp extends ServiceImpl<MatchActivityDao, MatchActivity> implements MatchActivityService {
    @Autowired
    private UserService userService;
    @Autowired
    private IUserCertificationService certificationService;
    @Autowired
    private IUserDataService userDataService;

    @Override
    public Result saveMatchActivity(MatchActivity matchActivity) {
        UserEntity userEntity = userService.getById(matchActivity.getMatchUserId());
        if (userEntity == null) {
            return Result.error("红娘不存在");
        }
        if (userEntity.getIsMatchmaker() != 2) {
            return Result.error("选中的红娘未通过实名认证");
        }
        UserCertification certification = certificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", userEntity.getUserId()).eq("auth_type", 2));
        if (certification == null) {
            return Result.error("红娘实名认证不存在");
        }
        matchActivity.setRegionsProvince(certification.getTakeProvince());
        if (matchActivity.getMoney().compareTo(BigDecimal.ZERO) == 0) {
            matchActivity.setIsFree(2);
        } else {
            matchActivity.setIsFree(1);
        }
        if (matchActivity.getActivityId() != null) {
            return Result.upStatus(baseMapper.updateById(matchActivity));
        } else {
            matchActivity.setStatus(1);
            matchActivity.setPayMoney(BigDecimal.ZERO);
            matchActivity.setRefundMoney(BigDecimal.ZERO);
            matchActivity.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(matchActivity));
        }
    }

    @Override
    public IPage<MatchActivityVo> getMatchActivityList(Integer page, Integer limit, MatchActivityVo matchActivity) {
        Page<MatchActivityVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getMatchActivityList(pages, matchActivity);
    }

    @Override
    public IPage<MatchActivityVo> getUserMatchActivityList(Integer page, Integer limit, Long userId, MatchActivityVo matchActivity) {
        Page<MatchActivityVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<MatchActivityVo> matchActivityList = baseMapper.getMatchActivityList(pages, matchActivity);
        for (MatchActivityVo record : matchActivityList.getRecords()) {
            record.setSignUserList(baseMapper.getSignUserAvatar(record.getActivityId()));
        }
        return matchActivityList;

    }

    @Override
    public MatchActivityVo getMatchActivityInfo(Long activityId, Long userId) {
        MatchActivityVo matchActivityInfo = baseMapper.getMatchActivityInfo(activityId, userId);

        matchActivityInfo.setSignUserList(baseMapper.getSignUserAvatar(activityId));


        return matchActivityInfo;

    }

    @Override
    public IPage<MatchActivityVo> getMySignActivityList(Long userId, Integer page, Integer limit, MatchActivityVo matchActivity) {

        Page<MatchActivityVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<MatchActivityVo> matchActivityList = baseMapper.getMySignActivityList(pages, matchActivity, userId);
        for (MatchActivityVo record : matchActivityList.getRecords()) {
            record.setSignUserList(baseMapper.getSignUserAvatar(record.getActivityId()));
        }
        return matchActivityList;

    }

    @Override
    public IPage<MatchActivityVo> getAdminMatchActivityList(Integer page, Integer limit, MatchActivityVo matchActivity) {
        Page<MatchActivityVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getAdminMatchActivityList(pages, matchActivity);

    }

    @Override
    public Result matchCloseActivity(Long userId, Long activityId) {
        MatchActivity matchActivity = baseMapper.selectById(activityId);
        if (matchActivity == null) {
            return Result.error("活动不存在");
        }
        if (!matchActivity.getMatchUserId().equals(userId)) {
            return Result.error("你无权操作");
        }
        if (matchActivity.getStatus()!=4){
            return Result.error("现在无法取消");
        }
        matchActivity.setStatus(3);
        return Result.upStatus(baseMapper.updateById(matchActivity));
    }
}
