package com.sqx.modules.loveKey.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.loveKey.entity.LoveKey;
import com.sqx.modules.loveKey.mapper.LoveKeyMapper;
import com.sqx.modules.loveKey.service.LoveKeyBuyRecordService;
import com.sqx.modules.loveKey.service.LoveKeyService;
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.pay.service.WxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Objects;

/**
* @author Administrator
* @description 针对表【love_key(钥匙配置)】的数据库操作Service实现
* @createDate 2025-03-06 15:11:25
*/
@Service
public class LoveKeyServiceImpl extends ServiceImpl<LoveKeyMapper, LoveKey>
    implements LoveKeyService{
    
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayService aliPayService;
    @Autowired
    private UserDao userDao;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private LoveKeyBuyRecordService loveKeyBuyRecordService;

    @Override
    public Result saveInfo(LoveKey loveKey) {
        this.save(loveKey);
        return Result.success();
    }

    @Override
    public Result updateInfo(LoveKey loveKey) {
        this.updateById(loveKey);
        return Result.success();
    }

    @Override
    public Result delete(LoveKey loveKey) {
        this.removeById(loveKey.getId());
        return Result.success();
    }

    @Override
    public Result pageInfo(Integer page, Integer limit, LoveKey loveKey) {
        Page<LoveKey> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        QueryWrapper<LoveKey> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("num");
        IPage<LoveKey> loveKeyIPage = this.page(pages, queryWrapper);

        return Result.success().put("data", loveKeyIPage);
    }

    @Override
    public Result listInfo() {
        QueryWrapper<LoveKey> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("num");
        return Result.success().put("data", this.list(queryWrapper));
    }

    @Override
    public Result buyLoveKey(Long userId, Long id, Integer classify) throws Exception {
        LoveKey loveKey = this.getById(id);
        if (Objects.isNull(loveKey)) {
            return Result.error("钥匙信息不存在");
        }

        if (0 == classify) {
            //余额
            UserMoney wallet = userMoneyService.selectUserMoneyByUserId(userId);
            if (wallet.getMoney().compareTo(loveKey.getPrice()) >= 0) {
                userMoneyService.updateMoney(2, userId, loveKey.getPrice().doubleValue());
                return buyLoveKeyCallback(userId, id, 0);
            } else {
                return Result.error("你的余额不足,请充值后重试!");
            }
        } else if (classify == 1 || classify == 2 || classify == 3) {
            //微信
            return wxService.buyLoveKey(userId, id, classify);
        } else if (classify == 4 || classify == 5) {
            //支付宝支付
            return aliPayService.buyLoveKey(userId, id, classify);
        } else {
            return Result.error("支付方式错误!");
        }
    }

    @Override
    public Result buyLoveKeyCallback(Long userId, Long id, Integer classify) {
        LoveKey loveKey = this.getById(id);
        if (loveKey == null) {
            return Result.error("钥匙信息不存在");
        }
        userDao.addUserLoveKey(userId, loveKey.getNum());

        UserMoneyDetails moneyDetails = new UserMoneyDetails();
        moneyDetails.setTitle("购买钥匙: " + loveKey.getNum() + "个");
        moneyDetails.setMoney(loveKey.getPrice());
        moneyDetails.setUserId(userId);
        moneyDetails.setClassify(classify);
        moneyDetails.setType(2);
        moneyDetails.setState(2);
        moneyDetails.setContent("购买钥匙(" + loveKey.getNum() + ")个花费:" + loveKey.getPrice() + "元");
        moneyDetails.setCreateTime(DateUtils.format(new Date()));
        userMoneyDetailsService.save(moneyDetails);
        //上级分成
        userMoneyService.superiors(userId, loveKey.getPrice(), 2);
        loveKeyBuyRecordService.saveRecord(userId, loveKey.getNum(), 1, "购买钥匙");
        return Result.success();
    }

    @Override
    public Result updateUserLoveKeyNum(Long userId, Integer type, Integer num) {
        if (userId == null || type == null) {
            return Result.error("参数错误");
        }
        if (num == null || num <= 0) {
            return Result.error("请输入有效数量");
        }
        UserEntity user = userService.getById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        Integer current = user.getLoveKeyNum() == null ? 0 : user.getLoveKeyNum();
        int newVal;
        if (type == 1) {
            newVal = current + num;
        } else if (type == 2) {
            newVal = Math.max(0, current - num);
        } else {
            return Result.error("修改类型错误");
        }
        UserEntity update = new UserEntity();
        update.setUserId(userId);
        update.setLoveKeyNum(newVal);
        userService.updateById(update);
        loveKeyBuyRecordService.saveRecord(userId, num, type, type == 1 ? "管理员增加钥匙" : "管理员减少钥匙");
        return Result.success();
    }
}




