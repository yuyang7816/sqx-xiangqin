package com.sqx.modules.recommend.service.impl;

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
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.recommend.dao.RecommendDao;
import com.sqx.modules.recommend.entity.SuperRecommend;
import com.sqx.modules.recommend.service.RecommendService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Objects;

/**
 * 超级推荐套餐
 */
@Service
public class RecommendServiceImpl extends ServiceImpl<RecommendDao, SuperRecommend> implements RecommendService {

    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayService aliPayService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Lazy
    @Autowired
    private IUserDataService userDataService;

    @Override
    public Result saveInfo(SuperRecommend recommend) {
        this.save(recommend);
        return Result.success();
    }

    @Override
    public Result updateInfo(SuperRecommend recommend) {
        this.updateById(recommend);
        return Result.success();
    }

    @Override
    public Result delete(Integer id) {
        this.removeById(id);
        return Result.success();
    }

    @Override
    public Result pageInfo(Integer page, Integer limit) {
        Page<SuperRecommend> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        QueryWrapper<SuperRecommend> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("num");
        IPage<SuperRecommend> result = this.page(pages, queryWrapper);
        return Result.success().put("data", result);
    }

    @Override
    public Result listInfo() {
        QueryWrapper<SuperRecommend> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("num");
        return Result.success().put("data", this.list(queryWrapper));
    }

    @Override
    public Result buyRecommend(Long userId, Long id, Integer classify) throws Exception {
        if (id == null) {
            return Result.error("请选择购买套餐");
        }
        if (classify == null) {
            return Result.error("请选择支付方式");
        }
        SuperRecommend recommend = this.getById(id);
        if (Objects.isNull(recommend)) {
            return Result.error("推荐套餐不存在");
        }
        UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", userId).last("limit 1"));
        if (userData == null) {
            return Result.error("请先完善个人资料");
        }

        if (classify == 0) {
            UserMoney wallet = userMoneyService.selectUserMoneyByUserId(userId);
            if (wallet == null || wallet.getMoney().compareTo(recommend.getPrice()) < 0) {
                return Result.error("账户余额不足");
            }
            userMoneyService.updateMoney(2, userId, recommend.getPrice().doubleValue());
            return buyRecommendCallback(userId, id, 0);
        } else if (classify == 1 || classify == 2 || classify == 3) {
            return wxService.buyRecommend(userId, id, classify);
        } else if (classify == 4 || classify == 5) {
            return aliPayService.buyRecommend(userId, id, classify);
        } else {
            return Result.error("支付方式错误!");
        }
    }

    @Override
    public Result buyRecommendCallback(Long userId, Long id, Integer classify) {
        int addNum = 1;
        SuperRecommend recommend = null;
        if (id != null) {
            recommend = this.getById(id);
            if (recommend != null && recommend.getNum() != null && recommend.getNum() > 0) {
                addNum = recommend.getNum();
            }
        }
        UserEntity userEntity = userService.getById(userId);
        if (userEntity == null) {
            return Result.error("用户不存在");
        }
        int day = userEntity.getDayRecommendCount() == null ? 0 : userEntity.getDayRecommendCount();
        int update = userEntity.getUpdateRecommendCount() == null ? 0 : userEntity.getUpdateRecommendCount();
        userEntity.setDayRecommendCount(day + addNum);
        userEntity.setUpdateRecommendCount(update + addNum);
        userService.updateById(userEntity);

        UserMoneyDetails moneyDetails = new UserMoneyDetails();
        moneyDetails.setUserId(userId);
        moneyDetails.setTitle("购买《强力推荐》次数:" + addNum + "次");
        moneyDetails.setContent("购买《强力推荐》次数:" + addNum + "次");
        moneyDetails.setClassify(classify);
        moneyDetails.setType(2);
        moneyDetails.setState(2);
        if (recommend != null && recommend.getPrice() != null) {
            moneyDetails.setMoney(recommend.getPrice());
            moneyDetails.setContent("花费" + recommend.getPrice() + "元购买《强力推荐》次数:" + addNum + "次");
            userMoneyService.superiors(userId, recommend.getPrice(), 3);
        }
        moneyDetails.setCreateTime(DateUtils.format(new Date()));
        userMoneyDetailsService.save(moneyDetails);
        return Result.success();
    }
}
