package com.sqx.modules.userGetPhoneRecord.service.impl;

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
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import com.sqx.modules.userGetPhoneRecord.entity.UserGetPhoneRecord;
import com.sqx.modules.userGetPhoneRecord.mapper.UserGetPhoneRecordMapper;
import com.sqx.modules.userGetPhoneRecord.service.UserGetPhoneRecordService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;

@Service
public class UserGetPhoneRecordServiceImpl extends ServiceImpl<UserGetPhoneRecordMapper, UserGetPhoneRecord>
        implements UserGetPhoneRecordService {

    @Autowired
    private IUserDataService userDataService;
    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayService aliPayService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result useGetPhone(Long userId, Long dataId) {
        if (dataId == null) {
            return Result.error("资料id不能为空");
        }
        UserData userData = userDataService.getById(dataId);
        if (userData == null) {
            return Result.error("资料不存在");
        }
        Long buyUserId = userData.getUserId();
        if (userId.equals(buyUserId)) {
            return Result.error("不能获取自己的联系方式");
        }
        if (hasRecord(userId, buyUserId)) {
            return Result.success("已获取过联系方式");
        }
        UserEntity user = userService.getById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        int loveKeyNum = user.getLoveKeyNum() == null ? 0 : user.getLoveKeyNum();
        if (loveKeyNum <= 0) {
            return Result.error("解锁钥匙数量不足");
        }
        UserEntity update = new UserEntity();
        update.setUserId(userId);
        update.setLoveKeyNum(loveKeyNum - 1);
        userService.updateById(update);

        UserGetPhoneRecord record = new UserGetPhoneRecord();
        record.setUserId(userId);
        record.setBuyUserId(buyUserId);
        record.setType(1);
        record.setMoney(BigDecimal.ZERO);
        record.setCreateTime(new Date());
        save(record);
        return Result.success("获取成功");
    }

    @Override
    public Result getPostPushPhone(Long userId, Long targetUserId) {
        if (targetUserId == null) {
            return Result.error("用户id不能为空");
        }
        if (!hasRecord(userId, targetUserId)) {
            return Result.error("尚未获取该用户联系方式");
        }
        UserEntity target = userService.getById(targetUserId);
        if (target == null || StringUtils.isBlank(target.getPhone())) {
            return Result.error("对方未绑定手机号");
        }
        return Result.success().put("data", target.getPhone());
    }

    @Override
    public Result buyPhone(Long userId, Long dataId, Integer classify) throws Exception {
        if (dataId == null || classify == null) {
            return Result.error("参数错误");
        }
        UserData userData = userDataService.getById(dataId);
        if (userData == null) {
            return Result.error("资料不存在");
        }
        if (userId.equals(userData.getUserId())) {
            return Result.error("不能购买自己的联系方式");
        }
        if (hasRecord(userId, userData.getUserId())) {
            return Result.success("已获取过联系方式");
        }
        BigDecimal money = getPhonePrice();
        if (classify == 0) {
            UserMoney wallet = userMoneyService.selectUserMoneyByUserId(userId);
            if (wallet.getMoney().compareTo(money) >= 0) {
                userMoneyService.updateMoney(2, userId, money.doubleValue());
                return buyPhoneCallback(userId, dataId, 0);
            }
            return Result.error("余额不足,请充值后重试");
        }
        if (classify == 1 || classify == 2 || classify == 3) {
            return wxService.buyPhone(userId, dataId, classify);
        }
        if (classify == 4 || classify == 5) {
            return aliPayService.buyPhone(userId, dataId, classify);
        }
        return Result.error("支付方式错误");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result buyPhoneCallback(Long userId, Long dataId, Integer classify) {
        UserData userData = userDataService.getById(dataId);
        if (userData == null) {
            return Result.error("资料不存在");
        }
        Long buyUserId = userData.getUserId();
        if (hasRecord(userId, buyUserId)) {
            return Result.success("已获取过联系方式");
        }
        BigDecimal money = getPhonePrice();
        UserGetPhoneRecord record = new UserGetPhoneRecord();
        record.setUserId(userId);
        record.setBuyUserId(buyUserId);
        record.setType(2);
        record.setMoney(money);
        record.setCreateTime(new Date());
        save(record);

        UserMoneyDetails moneyDetails = new UserMoneyDetails();
        moneyDetails.setUserId(userId);
        moneyDetails.setTitle("花费" + money + "元获取联系方式");
        moneyDetails.setContent("花费" + money + "元获取联系方式");
        moneyDetails.setMoney(money);
        moneyDetails.setClassify(classify);
        moneyDetails.setType(2);
        moneyDetails.setState(2);
        moneyDetails.setCreateTime(DateUtils.format(new Date()));
        userMoneyDetailsService.save(moneyDetails);
        userMoneyService.superiors(userId, money, 4);
        return Result.success("购买成功");
    }

    @Override
    public Result getByPhoneList(Integer page, Integer limit, Long userId, Integer type) {
        Page<UserGetPhoneRecord> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<UserGetPhoneRecord> result = baseMapper.getByPhoneList(pages, userId, type);
        return Result.success().put("data", result);
    }

    private boolean hasRecord(Long userId, Long buyUserId) {
        return count(new QueryWrapper<UserGetPhoneRecord>()
                .eq("user_id", userId)
                .eq("buy_user_id", buyUserId)) > 0;
    }

    private BigDecimal getPhonePrice() {
        CommonInfo priceInfo = commonInfoService.findOne(324);
        if (priceInfo == null || StringUtils.isBlank(priceInfo.getValue())) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(priceInfo.getValue());
    }
}
