package com.sqx.modules.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.*;
import com.sqx.modules.app.entity.*;
import com.sqx.modules.app.service.*;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import jodd.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

@Service
@Slf4j
public class UserMoneyServiceImpl extends ServiceImpl<UserMoneyDao, UserMoney> implements UserMoneyService {
    @Autowired
    private UserMoneyDetailsDao userMoneyDetailsDao;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayService aliPayService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private IUserDataService userDataService;
    @Autowired
    private UserService userService;


    @Override
    public void updateMoney(int i, Long userId, double money) {
        baseMapper.updateMayMoney(i, userId, money);
    }

    @Override
    public UserMoney selectUserMoneyByUserId(Long userId) {
        return baseMapper.selectOne(new QueryWrapper<UserMoney>().eq("user_id", userId));
    }

    @Override
    public Double selectMyProfit(Long userId) {

        return userMoneyDetailsDao.selectMyProfit(userId);
    }


    @Override
    public IPage<UserMoneyDetails> balanceDetailed(Integer page, Integer limit, Long userId,Integer classify) {
        Page<UserMoneyDetails> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
        }
        return userMoneyDetailsDao.balanceDetailed(pages, userId,classify);
    }

    @Override
    public Result rechargeMoney(Long userId, BigDecimal money, Integer classify) throws Exception {
        if (classify == 1 || classify == 2 || classify == 3) {
            //微信
            return wxService.payMoney(userId, money, classify);
        } else if (classify == 4 || classify == 5) {
            //支付宝支付
            return aliPayService.payMoney(userId, money, classify);
        } else {
            return Result.error("支付方式错误!");
        }
    }

    @Override
    public Result buyRecommend(Long userId, BigDecimal money) {
        UserMoney userMoney = baseMapper.selectOne(new QueryWrapper<UserMoney>().eq("user_id", userId));
        if (userMoney.getMoney().compareTo(money) >= 0) {
            baseMapper.updateMayMoney(2, userId, money.doubleValue());
            return userDataService.recommendCallback(userId, money, 0);
        } else {
            return Result.error("账户余额不足");
        }


    }

    @Override
    public Result rechargeMoneyCallback(Long userId, BigDecimal money, Integer classify) {
        this.updateMoney(1, userId, money.doubleValue());
        UserMoneyDetails moneyDetails = new UserMoneyDetails();
        moneyDetails.setTitle("余额充值");
        moneyDetails.setMoney(money);
        moneyDetails.setUserId(userId);
        moneyDetails.setClassify(classify);
        moneyDetails.setType(1);
        moneyDetails.setState(2);
        moneyDetails.setContent("余额充值:" + money + "元");
        moneyDetails.setCreateTime(DateUtils.format(new Date()));
        return userMoneyDetailsService.save(moneyDetails) ? Result.success() : Result.error();


    }


    /**
     * 上级分成
     * @param userId 用户id
     * @param money 用户金额
     * @param type 1余额充值 2开通会员 3强力推荐 4获取手机号
     */
    @Override
    public void superiors(Long userId,BigDecimal money,Integer type){
        UserEntity userEntity = userService.getById(userId);
        CommonInfo commonInfo = commonInfoService.findOne(303);
        if ("是".equals(commonInfo.getValue())) {
            UserEntity parentEntity = userService.getOne(new QueryWrapper<UserEntity>().eq("invitation_code", userEntity.getInviterCode()));
            //一级分佣
            if (parentEntity != null) {
                if (parentEntity.getZhiRate().compareTo(BigDecimal.ZERO) > 0) {
                    BigDecimal rate = money.multiply(parentEntity.getZhiRate()).setScale(2, RoundingMode.HALF_UP);
                    parentEntity.setBalance(parentEntity.getBalance().add(rate));
                    userService.updateById(parentEntity);
                    userMoneyDetailsService.setParentMoneyDetails(userId, parentEntity.getUserId(), rate, 1,type);
                    UserEntity parentParentEntity = userService.getOne(new QueryWrapper<UserEntity>().eq("invitation_code", parentEntity.getInviterCode()));
                    //二级分佣
                    if (parentParentEntity != null) {
                        if (parentParentEntity.getFeiRate().compareTo(BigDecimal.ZERO) > 0) {
                            rate = money.multiply(parentParentEntity.getFeiRate()).setScale(2, RoundingMode.HALF_UP);
                            parentParentEntity.setBalance(parentParentEntity.getBalance().add(rate));
                            userService.updateById(parentParentEntity);
                            userMoneyDetailsService.setParentMoneyDetails(userId, parentParentEntity.getUserId(), rate, 2,type);
                        }
                    }
                }
            }
        }
    }
}
