package com.sqx.modules.scBrowse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.scBrowse.dao.ScBrowseDao;
import com.sqx.modules.scBrowse.entity.ScBrowse;
import com.sqx.modules.scBrowse.service.ScBrowseService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ScBrowseServiceImpl extends ServiceImpl<ScBrowseDao, ScBrowse> implements ScBrowseService {

    @Autowired
    private ScBrowseDao browseDao;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private IUserDataService userDataService;
    @Autowired
    private UserService userService;

    @Override
    public IPage<ScBrowse> getMyBrowse(Long userId, Integer page, Integer limit) {
        return pageBrowse(new QueryWrapper<ScBrowse>().eq("user_id", userId), page, limit, false);
    }

    @Override
    public IPage<ScBrowse> getBrowseMe(Long userId, Integer page, Integer limit) {
        return pageBrowse(new QueryWrapper<ScBrowse>().eq("by_user_id", userId), page, limit, true);
    }

    @Override
    public IPage<ScBrowse> adminPage(String userName, String phone, Integer type, Integer page, Integer limit) {
        return adminPage(null, userName, phone, type, page, limit);
    }

    @Override
    public IPage<ScBrowse> adminPage(Long userId, String userName, String phone, Integer type, Integer page, Integer limit) {
        QueryWrapper<ScBrowse> wrapper = new QueryWrapper<>();
        List<Long> filterUserIds = resolveFilterUserIds(userName, phone);
        if (StringUtils.isNotBlank(userName) || StringUtils.isNotBlank(phone)) {
            if (filterUserIds.isEmpty()) {
                Page<ScBrowse> empty = new Page<>(page != null ? page : 1, limit != null ? limit : 10);
                empty.setRecords(Collections.emptyList());
                empty.setTotal(0);
                return empty;
            }
            // 昵称/手机号：匹配访问人或被访问人任意一方
            wrapper.and(w -> w.in("user_id", filterUserIds).or().in("by_user_id", filterUserIds));
        }
        if (userId != null) {
            if (type != null && type == 2) {
                wrapper.eq("by_user_id", userId);
            } else {
                wrapper.eq("user_id", userId);
            }
        }
        boolean visitorProfile = type != null && type == 2;
        return pageBrowse(wrapper, page, limit, visitorProfile);
    }

    private List<Long> resolveFilterUserIds(String userName, String phone) {
        if (StringUtils.isBlank(userName) && StringUtils.isBlank(phone)) {
            return Collections.emptyList();
        }
        QueryWrapper<UserEntity> qw = new QueryWrapper<>();
        qw.select("user_id");
        if (StringUtils.isNotBlank(userName)) {
            qw.like("user_name", userName.trim());
        }
        if (StringUtils.isNotBlank(phone)) {
            qw.like("phone", phone.trim());
        }
        return userService.list(qw).stream().map(UserEntity::getUserId).collect(Collectors.toList());
    }

    private IPage<ScBrowse> pageBrowse(QueryWrapper<ScBrowse> wrapper, Integer page, Integer limit, boolean visitorProfile) {
        Page<ScBrowse> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
        }
        wrapper.orderByDesc("update_time");
        IPage<ScBrowse> result = browseDao.selectPage(pages, wrapper);
        fillUserNames(result.getRecords());
        for (ScBrowse scBrowse : result.getRecords()) {
            Long profileUserId = visitorProfile ? scBrowse.getUserId() : scBrowse.getByUserId();
            if (profileUserId != null) {
                // 列表仅取展示字段，避免实体与库表字段不完全一致时整行 select 失败
                UserData userData = userDataService.getOne(new QueryWrapper<UserData>()
                        .select("data_id", "user_id", "user_img", "sex", "birthday",
                                "location_province", "location_city", "location_county",
                                "marriage_status", "education", "user_height", "career", "income")
                        .eq("user_id", profileUserId)
                        .last("limit 1"));
                if (userData != null) {
                    UserEntity user = userService.getOne(new QueryWrapper<UserEntity>()
                            .select("avatar")
                            .eq("user_id", profileUserId)
                            .last("limit 1"));
                    if (user != null) {
                        userData.setAvatar(user.getAvatar());
                    }
                    scBrowse.setUserData(userData);
                }
            }
        }
        return result;
    }

    private void fillUserNames(List<ScBrowse> records) {
        if (records == null || records.isEmpty()) {
            return;
        }
        Set<Long> ids = new HashSet<>();
        for (ScBrowse row : records) {
            if (row.getUserId() != null) {
                ids.add(row.getUserId());
            }
            if (row.getByUserId() != null) {
                ids.add(row.getByUserId());
            }
        }
        if (ids.isEmpty()) {
            return;
        }
        Map<Long, UserEntity> userMap = new HashMap<>();
        List<UserEntity> users = userService.list(new QueryWrapper<UserEntity>()
                .select("user_id", "user_name", "phone")
                .in("user_id", ids));
        for (UserEntity u : users) {
            userMap.put(u.getUserId(), u);
        }
        for (ScBrowse row : records) {
            UserEntity visitor = userMap.get(row.getUserId());
            if (visitor != null) {
                row.setUserName(visitor.getUserName());
                row.setPhone(visitor.getPhone());
            }
            UserEntity visited = userMap.get(row.getByUserId());
            if (visited != null) {
                row.setByUserName(visited.getUserName());
                row.setByPhone(visited.getPhone());
            }
        }
    }

    @Override
    public int countBrowseMe(Long userId) {
        if (userId == null) {
            return 0;
        }
        Integer count = browseDao.selectCount(new QueryWrapper<ScBrowse>().eq("by_user_id", userId));
        return count == null ? 0 : count;
    }

    @Override
    public Result addBrowse(Long userId, Long byUserId) {
        if (userId == null || byUserId == null || userId.equals(byUserId)) {
            return Result.success();
        }
        int browseScore = Integer.parseInt(commonInfoService.findOne(315).getValue());
        int validCount = Integer.parseInt(commonInfoService.findOne(320).getValue());
        int dayCount = baseMapper.getDayBrowseCount(userId);
        if (validCount == 0 || dayCount < validCount) {
            UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", byUserId));
            if (userData != null) {
                userDataService.updateUserDataFraction(userData.getDataId(), 1, browseScore, null, 7);
            }
        }
        ScBrowse scBrowse = baseMapper.selectOne(new QueryWrapper<ScBrowse>().eq("user_id", userId).eq("by_user_id", byUserId));
        if (scBrowse != null) {
            scBrowse.setUpdateTime(LocalDateTime.now());
            baseMapper.updateById(scBrowse);
        } else {
            scBrowse = new ScBrowse();
            scBrowse.setUserId(userId);
            scBrowse.setByUserId(byUserId);
            scBrowse.setUpdateTime(LocalDateTime.now());
            baseMapper.insert(scBrowse);
        }
        return Result.success();
    }

    @Override
    public Result deleteBrowse(Long userId, Long browseId) {
        QueryWrapper<ScBrowse> wrapper = new QueryWrapper<>();
        if (userId != null) {
            wrapper.eq("user_id", userId);
        }
        if (browseId != null) {
            wrapper.eq("browse_id", browseId);
        }
        if (userId == null && browseId == null) {
            return Result.error("参数错误");
        }
        return remove(wrapper) ? Result.success() : Result.error();
    }
}
