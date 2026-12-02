package com.sqx.modules.signMatchActivity.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.qcloud.cos.sign.Sign;
import com.sqx.common.utils.DateUtils;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.matchActivity.entity.MatchActivity;
import com.sqx.modules.matchActivity.service.MatchActivityService;
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.signMatchActivity.entity.SignMatchActivity;
import com.sqx.modules.signMatchActivity.dao.SignMatchActivityDao;
import com.sqx.modules.signMatchActivity.service.SignMatchActivityService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 活动报名记录 服务实现类
 * @author wuChang
 * @since 2024-01-29
 */
@Service
public class SignMatchActivityServiceImp extends ServiceImpl<SignMatchActivityDao, SignMatchActivity> implements SignMatchActivityService {

    @Autowired
    private MatchActivityService matchActivityService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private AliPayService aliPayService;
    @Autowired
    private WxService wxService;
    @Autowired
    private IUserCertificationService certificationService;

    private final ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);


    @Override
    public IPage<SignMatchActivity> getSignMatchActivityList(Integer page, Integer limit, SignMatchActivity signMatchActivity) {
        Page<SignMatchActivity> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.selectPage(pages, new QueryWrapper<>(signMatchActivity).orderByAsc("sort"));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result signActivity(Long userId, Long activityId, Integer classify) throws Exception {

        MatchActivity matchActivity = matchActivityService.getById(activityId);
        if (matchActivity == null) {
            return Result.error("活动不存在");
        }
        if (matchActivity.getStatus() == 4) {
            return Result.error("活动报名已截止");
        }
        if (matchActivity.getStatus() != 1) {
            return Result.error("当前活动已满员或已结束");
        }
        UserEntity userEntity = userService.getById(userId);
        if (userEntity == null) {
            return Result.error("用户不存在,请重新登录");
        }
        UserCertification certification = certificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", userId).eq("auth_type", 1));
        if (certification == null || certification.getStatus() != 1) {
            return Result.error("请先实名认证");
        }
        SignMatchActivity signMatchActivity = baseMapper.selectOne(new QueryWrapper<SignMatchActivity>().eq("activity_id", activityId).eq("user_id", userId));
        if (signMatchActivity != null && signMatchActivity.getStatus() == 1) {
            return Result.error("已报名过了");
        }
        if (signMatchActivity != null && signMatchActivity.getStatus() == 2) {
            return Result.error("已取消无法再次报名");
        }
        if (userEntity.getSex() == null) {
            return Result.error("请先填写性别");
        }
        Integer count = baseMapper.selectCount(new QueryWrapper<SignMatchActivity>().eq("activity_id", activityId).eq("sex", userEntity.getSex()));
        if (userEntity.getSex() == 1) {
            if (count + 1 > matchActivity.getManPeople()) {
                return Result.error("男生报名人数已满");
            }
        } else {
            if (count + 1 > matchActivity.getWomanPeople()) {
                return Result.error("女生报名人数已满");
            }
        }
        //如果是收费
        if (matchActivity.getIsFree() == 1) {
            if (classify != null) {
                if (classify == 0) {
                    //余额
                    UserMoney wallet = userMoneyService.selectUserMoneyByUserId(userId);
                    if (wallet.getMoney().compareTo(matchActivity.getMoney()) >= 0) {
                        userMoneyService.updateMoney(2, userId, matchActivity.getMoney().doubleValue());
                        return paySignBack(userId, activityId, matchActivity.getMoney(), 0, null);
                    } else {
                        return Result.error("你的余额不足,请充值后重试!");
                    }

                } else if (classify == 1 || classify == 2 || classify == 3) {
                    //微信
                    return wxService.signActivity(userId, activityId, classify);
                } else if (classify == 4 || classify == 5) {
                    //支付宝支付
                    return aliPayService.signActivity(userId, activityId, classify);
                } else {
                    return Result.error("支付方式错误!");
                }
            } else {
                return Result.error("缺少支付参数!");
            }
            //如果是免费
        } else {
            return paySignBack(userId, activityId, BigDecimal.ZERO, null, null);
        }
    }

    @Override
    //    0余额充值 1app  2微信小程序  3公众号支付 4支付宝APP支付 5支付宝H5支付
    public Result paySignBack(Long userId, Long activityId, BigDecimal payMoney, Integer classify, String ordersNo) {
        UserEntity userEntity = userService.getById(userId);
        MatchActivity matchActivity = matchActivityService.getById(activityId);
        SignMatchActivity signMatchActivity = new SignMatchActivity();
        signMatchActivity.setActivityId(activityId);
        signMatchActivity.setUserId(userId);
        signMatchActivity.setCreateTime(LocalDateTime.now());
        signMatchActivity.setPayMoney(payMoney);
        if (classify == null) {
            signMatchActivity.setPayType(null);
        } else if (classify == 0) {
            signMatchActivity.setPayType(0);
        } else if (classify == 1 || classify == 2 || classify == 3) {
            signMatchActivity.setPayType(1);
        } else if (classify == 4 || classify == 5) {
            signMatchActivity.setPayType(2);
        }
        signMatchActivity.setPayTime(LocalDateTime.now());
        signMatchActivity.setStatus(1);
        signMatchActivity.setOrdersNo(ordersNo);
        signMatchActivity.setCreateTime(LocalDateTime.now());
        signMatchActivity.setSex(userEntity.getSex());
        baseMapper.insert(signMatchActivity);

        if (payMoney.compareTo(BigDecimal.ZERO) > 0) {
            String title;
            if (classify == 0) {
                title = "余额支付";
            } else if (classify == 1 || classify == 2 || classify == 3) {
                title = "微信支付";
            } else {
                title = "支付宝支付";
            }
            UserMoneyDetails moneyDetails = new UserMoneyDetails();
            moneyDetails.setTitle(title + payMoney + "元报名《" + matchActivity.getTitle() + "》成功");
            moneyDetails.setMoney(payMoney);
            moneyDetails.setUserId(userId);
            moneyDetails.setClassify(classify);
            moneyDetails.setType(2);
            moneyDetails.setState(2);
            moneyDetails.setContent(title + payMoney + "元报名《" + matchActivity.getTitle() + "》成功");
            moneyDetails.setCreateTime(DateUtils.format(new Date()));
            userMoneyDetailsService.save(moneyDetails);
        }
        return Result.success();
    }

    @Override
    public IPage<HashMap<String, String>> getActivityList(Long activityId, Integer page, Integer limit) {

        Page<SignMatchActivity> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getActivityList(pages, activityId);


    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result cancelSignActivity(Long userId, Long activityId) {
        MatchActivity matchActivity = matchActivityService.getById(activityId);
        if (matchActivity == null) {
            return Result.error("活动不存在");
        }
        if (!matchActivity.getEndTime().isAfter(LocalDateTime.now()) || (matchActivity.getStatus() != 1 && matchActivity.getStatus() != 2)) {
            return Result.error("当前状态无法取消");
        }
        SignMatchActivity signMatchActivity = baseMapper.selectOne(new QueryWrapper<SignMatchActivity>().eq("user_id", userId).eq("activity_id", activityId));
        if (signMatchActivity == null) {
            return Result.error("当前暂未报名");
        }
        boolean result;

        if (signMatchActivity.getPayMoney() != null && signMatchActivity.getPayMoney().compareTo(BigDecimal.ZERO) > 0) {
            //退款操作
            if (!cancelSign(userId, matchActivity.getTitle(), signMatchActivity)) {
                return Result.error("退款异常,请重试");
            }
        }
        signMatchActivity.setStatus(2);
        return Result.upStatus(baseMapper.updateById(signMatchActivity));

    }

    @Override
    public Result cancelAdminSignActivity(Long userId, Long activityId) {
        MatchActivity matchActivity = matchActivityService.getById(activityId);
        if (matchActivity == null) {
            return Result.error("活动不存在");
        }
        QueryWrapper<SignMatchActivity> wrapper = new QueryWrapper<SignMatchActivity>().eq("activity_id", activityId);
        if (userId != null) {
            wrapper.eq("user_id", userId);
        }
        List<SignMatchActivity> activityList = baseMapper.selectList(wrapper);
        for (SignMatchActivity signMatchActivity : activityList) {
            UserEntity userEntity = userService.getById(signMatchActivity.getUserId());
            if (userEntity != null) {
                if (signMatchActivity.getPayMoney() != null && signMatchActivity.getPayMoney().compareTo(BigDecimal.ZERO) > 0) {
                    //退款操作
                    if (!cancelSign(userId, matchActivity.getTitle(), signMatchActivity)) {
                        return Result.error("退款异常,请重试");
                    }

                }
            }
        }
        return Result.success();
    }


    private boolean cancelSign(Long userId, String title, SignMatchActivity signMatchActivity) {
        boolean result;
        if (signMatchActivity.getPayType() == 0) {
            UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
            userMoney.setMoney(userMoney.getMoney().add(signMatchActivity.getPayMoney()));
            userMoneyService.updateById(userMoney);

        } else if (signMatchActivity.getPayType() == 1) {
            result = wxService.refund(signMatchActivity.getOrdersNo(), signMatchActivity.getPayMoney());
            if (!result) {
                return false;
            }
        } else {
            result = aliPayService.aliRefund(signMatchActivity.getOrdersNo(), signMatchActivity.getPayMoney());
            if (!result) {
                return false;
            }
        }

        signMatchActivity.setStatus(2);
        baseMapper.updateById(signMatchActivity);

        UserMoneyDetails moneyDetails = new UserMoneyDetails();
        moneyDetails.setTitle("取消报名退款");
        moneyDetails.setMoney(signMatchActivity.getPayMoney());
        moneyDetails.setUserId(userId);
        moneyDetails.setClassify(0);
        moneyDetails.setType(1);
        moneyDetails.setState(2);
        moneyDetails.setContent("取消报名" + title + "成功,支付金额" + signMatchActivity.getPayMoney() + "已原路返回");
        moneyDetails.setCreateTime(DateUtils.format(new Date()));
        userMoneyDetailsService.save(moneyDetails);
        return true;
    }
}
