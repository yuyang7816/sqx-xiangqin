package com.sqx.modules.userRoleMatchmaker.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import com.sqx.modules.userData.vo.MatcherDataVo;
import com.sqx.modules.userRoleMatchmaker.entity.UserRoleMatchmaker;
import com.sqx.modules.userRoleMatchmaker.dao.UserRoleMatchmakerDao;
import com.sqx.modules.userRoleMatchmaker.service.UserRoleMatchmakerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.userRoleMatchmaker.vo.UserRoleMatchmakerVo;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 红娘接管用户表 服务实现类
 * @author wuChang
 * @since 2024-01-25
 */
@Service
public class UserRoleMatchmakerServiceImp extends ServiceImpl<UserRoleMatchmakerDao, UserRoleMatchmaker> implements UserRoleMatchmakerService {
    private final ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);

    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private IUserDataService userDataService;
    @Autowired
    private IUserCertificationService certificationService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result saveUserRoleMatchmaker(UserRoleMatchmaker userRoleMatchmaker) {
        UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", userRoleMatchmaker.getUserId()));
        if (userData == null) {
            return Result.error("用户还未添加资料或未通过审核,请重新选择");
        }
        UserEntity userEntity = userService.getById(userRoleMatchmaker.getMatchUserId());
        if (userEntity.getIsMatchmaker() != 2) {
            return Result.error("账号还未通过红娘认证");
        }
        reentrantReadWriteLock.writeLock().lock();
        try {
            //最大个数
            int maxCount = Integer.parseInt(commonInfoService.findOne(510).getValue());
            //当前红娘已接管未牵线用户个数
            Integer matchCount = baseMapper.selectCount(new QueryWrapper<UserRoleMatchmaker>().eq("match_user_id", userRoleMatchmaker.getMatchUserId()).eq("status", 1));

            if (matchCount >= maxCount) {
                return Result.error("每位红娘最多同时接管" + maxCount + "个未牵线用户");
            }
            Integer count = baseMapper.selectCount(new QueryWrapper<UserRoleMatchmaker>().eq("user_id", userRoleMatchmaker.getUserId()));
            if (count > 0) {
                return Result.error("当前用户已被其他红娘接管");
            } else {
                userRoleMatchmaker.setCreateTime(LocalDateTime.now());
                userRoleMatchmaker.setStatus(1);
                return Result.upStatus(baseMapper.insert(userRoleMatchmaker));
            }
        } catch (Exception e) {
            log.error("接管用户异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }

    @Override
    public IPage<UserRoleMatchmakerVo> getUserRoleMatchmakerList(Integer page, Integer limit, UserRoleMatchmakerVo userRoleMatchmakerVo) {
        Page<UserRoleMatchmakerVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getUserRoleMatchmakerList(pages, userRoleMatchmakerVo);
    }

    @Override
    public Result deleteUserRoleMatchmakerById(Long userId, Long roleId) {
        UserRoleMatchmaker userRoleMatchmaker = baseMapper.selectById(roleId);
        if (userRoleMatchmaker == null) {
            return Result.error("绑定信息不存在");
        } else {
            if (userId != null) {
                if (!userRoleMatchmaker.getMatchUserId().equals(userId)) {
                    return Result.error("非法操作");
                }
            }
            return Result.upStatus(baseMapper.deleteById(roleId));
        }


    }

    @Override
    public Result matchUpdateStatus(Long userId, Long roleId) {

        UserRoleMatchmaker userRoleMatchmaker = baseMapper.selectById(roleId);
        if (userRoleMatchmaker == null) {
            return Result.error("绑定信息不存在");
        } else {
            if (userId != null) {
                if (!userRoleMatchmaker.getMatchUserId().equals(userId)) {
                    return Result.error("非法操作");
                }
            }
        }
        if (userRoleMatchmaker.getStatus() == 1) {
            userRoleMatchmaker.setStatus(2);
            userRoleMatchmaker.setSuccessTime(LocalDateTime.now());
        }
        return Result.upStatus(baseMapper.updateById(userRoleMatchmaker));
    }

    @Override
    public IPage<MatcherDataVo> getAdminUserRoleMatchmakerList(Integer page, Integer limit, MatcherDataVo matcherDataVo) {

        Page<MatcherDataVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getAdminUserRoleMatchmakerList(pages, matcherDataVo);
    }

    @Override
    public Result getMatchInfoByUserId(Long loginUserId, Long userId) {
        UserEntity userEntity = userService.getById(loginUserId);
        if (userEntity == null) {
            return Result.error("用户信息不存在,请重新登录后重试");
        }
        if (userEntity.getIsVip() != 1) {
            return Result.error("你不是会员,请先开通会员");
        }
        UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", userId));
        if (userData == null) {
            return Result.error("用户资料已下架或不存在,请刷新后重试!");
        }
        UserRoleMatchmaker userRoleMatchmaker = baseMapper.selectOne(new QueryWrapper<UserRoleMatchmaker>().eq("user_id", userData.getUserId()));
        if (userRoleMatchmaker != null) {
            UserCertification certification = certificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", userRoleMatchmaker.getMatchUserId()).eq("auth_type", 2));
            if (certification == null) {
                return Result.error("红娘信息不存在或一已下架");
            } else {
                return Result.success().put("data", certification);
            }
        } else {
            return Result.error("当前用户未被红娘接管");
        }

    }

    @Override
    public IPage<UserRoleMatchmakerVo> getAllUserDataList(Integer page, Integer limit, Long loginUserId, String city) {

        Page<UserRoleMatchmakerVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getAllUserDataList(pages,loginUserId,city);


    }
}
