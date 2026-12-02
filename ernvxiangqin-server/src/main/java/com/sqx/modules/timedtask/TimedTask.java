package com.sqx.modules.timedtask;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.sqx.modules.matchActivity.service.MatchActivityService;
import com.sqx.modules.utils.SenInfoCheckUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class TimedTask {
    @Autowired
    private UserService userService;

    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private MatchActivityService activityService;

    /**
     * 用户VIP是否到期
     */
    @Scheduled(cron = "0/2 * * * * ?", zone = "Asia/Shanghai")
    public void checkUserTime() {
        List<UserEntity> list = userService.list(new QueryWrapper<UserEntity>().eq("is_vip", 1));
        for (UserEntity userEntity : list) {
            if (LocalDateTime.now().isAfter(userEntity.getVipEndTime())) {
                //将用户改为非会员
                userEntity.setIsVip(0);
                userService.updateById(userEntity);
            }
        }
    }

    @Scheduled(cron = "0/2 * * * * ?", zone = "Asia/Shanghai")
    public void closeActivity() {
        List<MatchActivity> activityList = activityService.list(new QueryWrapper<MatchActivity>().ne("status", 3));
        for (MatchActivity matchActivity : activityList) {
            if (!matchActivity.getSignTime().isAfter(LocalDateTime.now())) {
                matchActivity.setStatus(4);
                activityService.updateById(matchActivity);
            }
        }
    }

    /**
     * 用户VIP是否到期
     */
    @Scheduled(cron = "0/2 * * * * ?", zone = "Asia/Shanghai")
    public void advanceUserTime() {
        List<UserEntity> list = userService.list(new QueryWrapper<UserEntity>().eq("is_vip", 1));
        CommonInfo advance = commonInfoService.findOne(295);
        for (UserEntity userEntity : list) {
            LocalDate vipEndTime = userEntity.getVipEndTime().toLocalDate();
            LocalDate localDate = LocalDate.now().plusDays(Integer.parseInt(advance.getValue()));
            if (localDate.isEqual(vipEndTime) && userEntity.getIsPushVip() == 0) {
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                List<String> msgList = new ArrayList<>();
                msgList.add("相亲交友VIP会员");
                msgList.add(fmt.format(userEntity.getVipEndTime()));
                msgList.add("为了您的服务数据不中断,请及时续费");
                CommonInfo commonInfo = commonInfoService.findOne(294);
                if (StringUtils.isNotBlank(userEntity.getOpenId())) {
                    SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), commonInfo.getValue(), msgList, 3);
                }
                if (StringUtils.isNotEmpty(userEntity.getClientid())) {
                    userService.pushToSingle("VIP即将到期提醒", "为了您的服务数据不中断,请及时续费", userEntity.getClientid());
                }
                userEntity.setIsPushVip(1);
                userService.updateById(userEntity);
            }

        }
    }

    /**
     * 更新用户刷新次数
     */
    @Scheduled(cron = "0/2 * * * * ?", zone = "Asia/Shanghai")
    public void updateUserCount() {
        List<UserEntity> entityList = userService.list(new QueryWrapper<UserEntity>().eq("is_update", 0));
        for (UserEntity userEntity : entityList) {
            UserEntity entity = new UserEntity();
            entity.setUserId(userEntity.getUserId());
            if (userEntity.getIsVip() == 1) {
                if (userEntity.getUpdateRecommendCount() < userEntity.getDayRecommendCount()) {
                    entity.setUpdateRecommendCount(userEntity.getDayRecommendCount());
                }
            } else {
                int recommendCount = Integer.parseInt(commonInfoService.findOne(310).getValue());
                entity.setDayRecommendCount(recommendCount);
                entity.setUpdateRecommendCount(recommendCount);

            }

            entity.setIsUpdate(1);
            userService.updateById(entity);
        }
    }

    /**
     * 更新用户刷新状态(0点)
     */
    @Scheduled(cron = "0 0 0 * * ?", zone = "Asia/Shanghai")
    public void isUpdate() {
        List<UserEntity> entityList = userService.list(new QueryWrapper<UserEntity>().eq("is_update", 1));
        int recommendCount = Integer.parseInt(commonInfoService.findOne(310).getValue());
        for (UserEntity userEntity : entityList) {
            if (userEntity.getIsVip() != 1) {
                userEntity.setDayRecommendCount(recommendCount);
            }
            userEntity.setIsUpdate(0);
            userService.updateById(userEntity);
        }
    }
}
