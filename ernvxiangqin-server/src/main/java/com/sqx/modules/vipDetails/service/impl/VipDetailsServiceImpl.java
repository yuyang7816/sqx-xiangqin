package com.sqx.modules.vipDetails.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.pay.entity.PayDetails;
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.pay.service.PayDetailsService;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.vipDetails.dao.VipDetailsDao;
import com.sqx.modules.vipDetails.entity.VipDetails;
import com.sqx.modules.vipDetails.service.VipDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Service
public class VipDetailsServiceImpl extends ServiceImpl<VipDetailsDao, VipDetails> implements VipDetailsService {
    @Autowired
    private VipDetailsDao vipDetailsDao;
    @Autowired
    private WxService wxService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private AliPayService aliPayService;
    @Autowired
    private MessageService messageService;


    @Override
    public IPage<VipDetails> getVipDetailsList(Integer page, Integer limit,VipDetails vipDetails) {
        Page<VipDetails> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
        }
        return vipDetailsDao.selectPage(pages, new QueryWrapper<>(vipDetails).orderByDesc("update_time"));

    }

    @Override
    public Result insetVipDetails(VipDetails vipDetails) {
        VipDetails name = vipDetailsDao.selectOne(new QueryWrapper<VipDetails>().eq("vip_name", vipDetails.getVipName()));
        if (name != null) {
            return Result.error("会员分类名称不能重复!");
        }
        vipDetails.setUpdateTime(LocalDateTime.now());
        return Result.upStatus(vipDetailsDao.insert(vipDetails));

    }

    @Override
    public Result updateVipDetails(VipDetails vipDetails) {
        vipDetails.setUpdateTime(LocalDateTime.now());
        return Result.upStatus(vipDetailsDao.updateById(vipDetails));
    }

    @Override
    public Result deleteVipDetails(Long id) {
        return Result.upStatus(vipDetailsDao.deleteById(id));


    }

    @Override
    public Result userBuyVip(Long userId, Long id, Integer classify) throws Exception {
        VipDetails vipDetails = vipDetailsDao.selectById(id);
        if (vipDetails == null) {
            return Result.error("当前会员类型不存在!");
        }
        if (classify == 0) {
            //余额
            UserMoney wallet = userMoneyService.selectUserMoneyByUserId(userId);
            if (wallet.getMoney().compareTo(vipDetails.getMoney()) >= 0) {
                userMoneyService.updateMoney(2, userId, vipDetails.getMoney().doubleValue());
                return buyVipCallback(userId, id, 0);
            } else {
                return Result.error("你的余额不足,请充值后重试!");
            }

        } else if (classify == 1 || classify == 2 || classify == 3) {
            //微信
            return wxService.buyVip(userId, id, classify);
        } else if (classify == 4 || classify == 5) {
            //支付宝支付
            return aliPayService.buyVip(userId, id, classify);
        } else {
            return Result.error("支付方式错误!");
        }
    }



    /**
     * @param userId   用户id
     * @param id       会员Id
     * @param classify 支付类型
     */
    @Override
    public Result buyVipCallback(Long userId, Long id, Integer classify) {
        VipDetails vipDetails = vipDetailsDao.selectById(id);
        UserEntity userEntity = userService.getById(userId);
        userEntity.setIsVip(1);

        if (userEntity.getVipEndTime() != null) {
            if (LocalDateTime.now().isAfter(userEntity.getVipEndTime())) {
                userEntity.setVipEndTime(LocalDateTime.now().plusMonths(vipDetails.getVipMonthCount()));
            } else {
                userEntity.setVipEndTime(userEntity.getVipEndTime().plusMonths(vipDetails.getVipMonthCount()));
            }
        } else {
            userEntity.setVipEndTime(LocalDateTime.now().plusMonths(vipDetails.getVipMonthCount()));
        }

        int addRecommend = vipDetails.getAddRecommendCount() == null ? 0 : vipDetails.getAddRecommendCount();
        if (addRecommend > 0) {
            int updateRecommend = userEntity.getUpdateRecommendCount() == null ? 0 : userEntity.getUpdateRecommendCount();
            int dayRecommend = userEntity.getDayRecommendCount() == null ? 0 : userEntity.getDayRecommendCount();
            if (updateRecommend < addRecommend) {
                userEntity.setUpdateRecommendCount(addRecommend);
            }
            if (dayRecommend < addRecommend) {
                userEntity.setDayRecommendCount(addRecommend);
            }
        }

        int addPhone = vipDetails.getAddPhoneCount() == null ? 0 : vipDetails.getAddPhoneCount();
        if (addPhone > 0) {
            Integer msgNum = userEntity.getMsgNum();
            if (msgNum == null || msgNum != -1) {
                int currentMsgNum = msgNum == null ? 0 : msgNum;
                userEntity.setMsgNum(currentMsgNum + addPhone);
            }
        }

        userEntity.setIsPushVip(0);
        userService.updateById(userEntity);

        UserMoneyDetails moneyDetails = new UserMoneyDetails();
        moneyDetails.setTitle("购买会员《" + vipDetails.getVipName() + "》");
        moneyDetails.setMoney(vipDetails.getMoney());
        moneyDetails.setUserId(userId);
        moneyDetails.setClassify(classify);
        moneyDetails.setType(2);
        moneyDetails.setState(2);
        moneyDetails.setContent("购买会员《" + vipDetails.getVipName() + "》花费:" + vipDetails.getMoney() + "元");
        moneyDetails.setCreateTime(DateUtils.format(new Date()));
        userMoneyDetailsService.save(moneyDetails);
        //上级分成
        userMoneyService.superiors(userId, vipDetails.getMoney(), 2);
        return Result.success();
    }

    @Override
    public Result giveUserVip(Long userId, Integer num) {
        UserEntity userEntity = userService.getById(userId);
        if (userEntity.getVipEndTime() != null) {
            if (LocalDateTime.now().isAfter(userEntity.getVipEndTime())) {
                userEntity.setVipEndTime(LocalDateTime.now().plusDays(num));
            } else {
                userEntity.setVipEndTime(userEntity.getVipEndTime().plusDays(num));
            }
        } else {
            userEntity.setVipEndTime(LocalDateTime.now().plusDays(num));
        }
        userEntity.setIsVip(1);
        userService.updateById(userEntity);
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setUserId(userId.toString());
        messageInfo.setTitle("赠送会员");
        messageInfo.setContent("系统赠送您会员" + "共" + num + "天");
        messageInfo.setUserName(userEntity.getUserName());
        messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
        messageInfo.setCreateAt(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
        messageInfo.setIsSee("0");
        messageService.saveBody(messageInfo);
        return Result.success();
    }

    @Override
    public Result cancelUserVip(Long userId) {
        UserEntity userEntity = userService.getById(userId);
        userEntity.setIsVip(0);
        userEntity.setVipEndTime(LocalDateTime.now());
        return userService.updateById(userEntity) ? Result.success() : Result.error();
    }
}
