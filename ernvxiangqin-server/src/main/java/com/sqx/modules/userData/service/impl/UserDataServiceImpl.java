package com.sqx.modules.userData.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.exception.MatchInsertUserDataException;
import com.sqx.common.utils.DateUtils;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.fractionDetail.entity.FractionDetail;
import com.sqx.modules.fractionDetail.service.IFractionDetailService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.pay.service.AliPayService;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.scBrowse.service.ScBrowseService;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trends.service.ITrendsService;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.dao.UserDataDao;
import com.sqx.modules.userData.service.IUserDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.userData.vo.MatcherUserDataVo;
import com.sqx.modules.userData.vo.UserDataVo;
import com.sqx.modules.userRoleMatchmaker.entity.UserRoleMatchmaker;
import com.sqx.modules.userRoleMatchmaker.service.UserRoleMatchmakerService;
import com.sqx.modules.utils.BaiDuUtils;
import com.sqx.modules.utils.InvitationCodeUtil;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.shiro.crypto.hash.Sha256Hash;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 用户资料 服务实现类
 *
 * @author wuChang
 * @since 2023-09-22
 */
@Service
public class UserDataServiceImpl extends ServiceImpl<UserDataDao, UserData> implements IUserDataService {
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayService aliPayService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private IUserDataService userDataService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private ScBrowseService browseService;
    @Autowired
    private IFractionDetailService fractionDetailService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRoleMatchmakerService roleMatchmakerService;
    @Autowired
    private IUserCertificationService userCertificationService;
    @Autowired
    private ITrendsService trendsService;
    private final ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);

    private String normalizeMeasureValue(String value) {
        if (value == null) {
            return null;
        }
        String normalized = value.trim()
                .replace("+", "")
                .replace("cm", "")
                .replace("CM", "")
                .replace("kg", "")
                .replace("KG", "")
                .trim();
        return normalized.isEmpty() ? null : normalized;
    }

    @Override
    public Result saveUserData(UserData userData) {
        return persistUserData(userData, true);
    }

    @Override
    public Result adminSaveUserData(UserData userData) {
        return persistUserData(userData, false);
    }

    private Result persistUserData(UserData userData, boolean requireVerified) {
        userData.setUserHeight(normalizeMeasureValue(userData.getUserHeight()));
        userData.setUserWeight(normalizeMeasureValue(userData.getUserWeight()));
        auditUserDataContent(userData);
        if (userData.getUserId() == null && userData.getDataId() == null) {
            return Result.error("请选择发布用户");
        }
        if (userData.getUserId() != null) {
            UserEntity userEntity = userService.getById(userData.getUserId());
            if (userEntity == null) {
                return Result.error("用户不存在");
            }
            if (requireVerified && userEntity.getUserType() != 1) {
                throw new MatchInsertUserDataException("请先实名认证");
            }
        }
        if (userData.getDataId() != null) {
            return Result.upStatus(baseMapper.updateById(userData));
        }
        userData.setCreateTime(new Date());
        if (userData.getFraction() == null) {
            userData.setFraction(0);
        }
        if (userData.getDataStatus() == null) {
            userData.setDataStatus(1);
        }
        if (userData.getIsShow() == null) {
            userData.setIsShow(1);
        }
        return Result.upStatus(baseMapper.insert(userData));
    }

    private void auditUserDataContent(UserData userData) {
        String value = commonInfoService.findOne(332).getValue();
        if (!"2".equals(value)) {
            return;
        }
        if (BaiDuUtils.auditBaiDuText(userData.getInterest())) {
            throw new MatchInsertUserDataException("您填写的‘兴趣爱好’包含敏感词汇");
        }
        if (BaiDuUtils.auditBaiDuText(userData.getFeelingAngle())) {
            throw new MatchInsertUserDataException("您填写的‘感情观’包含敏感词汇");
        }
        if (BaiDuUtils.auditBaiDuText(userData.getIdealAspect())) {
            throw new MatchInsertUserDataException("您填写的’心仪的TA‘包含敏感词汇");
        }
        if (BaiDuUtils.auditBaiDuText(userData.getMyIntro())) {
            throw new MatchInsertUserDataException("您填写的‘关于我的’包含敏感词汇");
        }
        if (BaiDuUtils.auditBaiDuImg(userData.getUserImg())) {
            throw new MatchInsertUserDataException("您填写的‘个人形象展示’图片不合规");
        }
        if (BaiDuUtils.auditBaiDuText(userData.getRealName())) {
            throw new MatchInsertUserDataException("您填写的‘姓名’包含敏感词汇");
        }
    }

    @Override
    public IPage<UserData> getUserDataList(Integer page, Integer limit, String startTime, String endTime, UserDataVo userData) {
        Page<UserData> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        return baseMapper.getUserDataList(pages, startTime, endTime, userData);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result buyRecommend(Long userId, Integer classify) throws Exception {
        // 旧固定单价购买已废弃，请走 /app/recommend/buyRecommend?id=&classify=
        return Result.error("请选择推荐套餐后购买");
    }

    @Override
    public Result recommendCallback(Long userId, BigDecimal money, Integer classify) {
        UserEntity userEntity = userService.getById(userId);
        userEntity.setDayRecommendCount(userEntity.getDayRecommendCount() + 1);
        userService.updateById(userEntity);
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(userId);
        userMoneyDetails.setTitle("花费" + money + "元购买《强力推荐》次数:1次");
        userMoneyDetails.setContent("花费" + money + "元购买《强力推荐》次数:1次");
        userMoneyDetails.setClassify(classify);
        userMoneyDetails.setType(2);
        userMoneyDetails.setState(2);
        userMoneyDetails.setMoney(money);
        userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
        //上级分成
        userMoneyService.superiors(userId, money, 3);
        return userMoneyDetailsService.save(userMoneyDetails) ? Result.success() : Result.error();
    }

    @Override
    public UserData getUserDataInfo(Long userId, Long byUserId) {
        if (userId != null && byUserId != null && !userId.equals(byUserId)) {
            browseService.addBrowse(userId, byUserId);
        }
        return baseMapper.getUserDataInfo(userId, byUserId);

    }

    @Override
    public Result updateUserDataFraction(Long dataId, Integer type, int num, String username, Integer classify) {
        if (num > 0) {
            reentrantReadWriteLock.writeLock().lock();
            try {
                FractionDetail fractionDetail = new FractionDetail();
                UserData userData = baseMapper.selectById(dataId);
                fractionDetail.setDataId(userData.getDataId());
                fractionDetail.setUserId(userData.getUserId());
                fractionDetail.setClassify(classify);
                fractionDetail.setSysUserName(username);
                fractionDetail.setLastScore(userData.getFraction());
                fractionDetail.setUpdateScore(num);
                if (type == 1) {
                    fractionDetail.setType(1);
                    userData.setFraction(userData.getFraction() + num);
                } else {
                    fractionDetail.setType(2);
                    int count = userData.getFraction() - num;
                    if (count < 0) {
                        count = 0;
                    }
                    userData.setFraction(count);
                }
                UserData data = new UserData();
                data.setDataId(dataId);
                data.setFraction(userData.getFraction());
                baseMapper.updateById(data);
                fractionDetail.setNextScore(data.getFraction());
                fractionDetail.setCreateTime(LocalDateTime.now());
                return fractionDetailService.save(fractionDetail) ? Result.success() : Result.error();
            } catch (Exception e) {
                e.printStackTrace();
                log.error("操作异常：" + e.getMessage(), e);
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        } else {
            return Result.success();
        }

        return Result.error("系统繁忙，请稍后再试！");

    }

    @Override
    public IPage<UserData> getAppUserDataList(Integer page, Integer limit, UserDataVo userDataVo) {
        if (userDataVo.getExcludeUserId() == null && userDataVo.getUserId() != null) {
            userDataVo.setExcludeUserId(userDataVo.getUserId());
        }
        Page<UserData> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getAppUserDataList(pages, userDataVo);

    }

    @Override
    public List<UserData> getRandomUserDataList(Long userId, Integer limit) {
        int size = (limit == null || limit < 1) ? 2 : Math.min(limit, 20);
        Integer targetSex = null;
        if (userId != null) {
            UserData self = getOne(new QueryWrapper<UserData>().eq("user_id", userId).last("limit 1"));
            if (self != null && self.getSex() != null) {
                // 1男 2女：推荐异性
                if (self.getSex() == 1) {
                    targetSex = 2;
                } else if (self.getSex() == 2) {
                    targetSex = 1;
                }
            }
        }
        return baseMapper.getRandomUserDataList(userId, targetSex, size);
    }

    @Override
    public Result useRecommend(Long userId) {
        UserEntity userEntity = userService.getById(userId);
        if (userEntity == null) {
            return Result.error("用户不存在");
        }
        int updateRecommend = userEntity.getUpdateRecommendCount() == null ? 0 : userEntity.getUpdateRecommendCount();
        if (updateRecommend < 1) {
            return Result.error("强力推荐次数不足");
        }
        UserCertification certification = userCertificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", userId).eq("auth_type", 1));
        if (certification!=null && certification.getStatus() != 1) {
            return Result.error("请先实名认证");
        }
        int count = Integer.parseInt(commonInfoService.findOne(312).getValue());
        UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", userId));
        if (userData != null) {
            int fraction = userData.getFraction() == null ? 0 : userData.getFraction();
            userData.setFraction(fraction + count);
        } else {
            return Result.error("未发布资料,无法使用推荐");
        }
        userEntity.setUpdateRecommendCount(updateRecommend - 1);
        userService.updateById(userEntity);
        return Result.upStatus(baseMapper.updateById(userData));


    }

    @Override
    public IPage<UserData> getMatherDataList(Long userId, Integer page, Integer limit, UserDataVo userDataVo) {
        UserEntity userEntity = userService.getById(userId);
        if (userEntity.getIsMatchmaker() != 2) {
            return null;
        }
        Page<UserData> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        UserCertification certification = userCertificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", userId).eq("auth_type", 2));
        if (certification == null || certification.getStatus() != 1) {
            return null;
        }
        return baseMapper.getMatherDataList(pages, userId, certification.getTakeProvince(), userDataVo);
    }

    @Transactional(rollbackFor = MatchInsertUserDataException.class)
    @Override
    public Result matcherSaveUserData(MatcherUserDataVo matcherUserDataVo) {
        UserEntity matcherEntity = userService.getById(matcherUserDataVo.getMatcherUserId());
        if (matcherEntity.getIsMatchmaker() != 2) {
            return Result.error("你不是红娘无法创建");
        }
        UserEntity userEntity = userService.getOne(new QueryWrapper<UserEntity>().eq("phone", matcherUserDataVo.getPhone()));
        if (userEntity != null) {
            return Result.error("手机号已被其他账户绑定");
        } else {
            userEntity = new UserEntity();
        }
        //赠送vip
        int freeVip = Integer.parseInt(commonInfoService.findOne(306).getValue());
        if (freeVip > 0) {
            userEntity.setIsVip(1);
            userEntity.setVipEndTime(LocalDateTime.now().plusDays(freeVip));
        }
        userEntity.setPhone(matcherUserDataVo.getPhone());
        userEntity.setUserName(matcherUserDataVo.getPhone().replaceAll("(\\d{3})\\d*([0-9a-zA-Z]{4})", "$1****$2"));
        CommonInfo oneRate = commonInfoService.findOne(304);
        CommonInfo twoRate = commonInfoService.findOne(305);
        userEntity.setZhiRate(new BigDecimal(oneRate.getValue()));
        userEntity.setFeiRate(new BigDecimal(twoRate.getValue()));
        int recommendCount = Integer.parseInt(commonInfoService.findOne(310).getValue());
        userEntity.setDayRecommendCount(recommendCount);
        userEntity.setInvitationCode(InvitationCodeUtil.toSerialCode());
        //对密码进行MD5加密
        String salt = RandomStringUtils.randomAlphanumeric(20);
        userEntity.setPassword(new Sha256Hash(matcherUserDataVo.getPhone(), salt).toHex());
        userEntity.setSalt(salt);
        userEntity.setPlatform("红娘注册");
        userEntity.setCreateTime(LocalDateTime.now());
        userEntity.setStatus(1);
        userEntity.setUserType(0);
        userEntity.setIsMatchmaker(1);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        userEntity.setCreateTime(LocalDateTime.now());
        userService.save(userEntity);

        //给用户创建钱包
        UserMoney userMoney = new UserMoney();
        userMoney.setUserId(userEntity.getUserId());
        userMoney.setMoney(BigDecimal.valueOf(0));
        userMoneyService.save(userMoney);

        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setContent("恭喜您，账号注册成功！");
        messageInfo.setTitle("系统通知");
        messageInfo.setState(String.valueOf(6));
        messageInfo.setUserName(userEntity.getUserName());
        messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
        messageInfo.setCreateAt(sdf.format(new Date()));
        messageInfo.setIsSee("0");
        messageService.saveBody(messageInfo);
        //添加实名认证
        UserCertification userCertification = new UserCertification();
        userCertification.setRealName(matcherUserDataVo.getRealName());
        userCertification.setIdNumber(matcherUserDataVo.getIdNumber());
        userCertification.setUserId(userEntity.getUserId());
        userCertification.setIdCardFront(matcherUserDataVo.getIdCardFront());
        userCertification.setIdCardVerso(matcherUserDataVo.getIdCardVerso());
        userCertificationService.saveUserCertification(userCertification);
        //添加用户资料
        UserData userData = new UserData();
        userData.setReleaseType(2);
        userData.setMatcherUserId(matcherUserDataVo.getMatcherUserId());
        BeanUtils.copyProperties(matcherUserDataVo, userData);
        userData.setUserId(userEntity.getUserId());
        userData.setIsShow(matcherUserDataVo.getIsShow());
        saveUserData(userData);
        //将用户和红娘关联
        UserRoleMatchmaker userRoleMatchmaker = new UserRoleMatchmaker();
        userRoleMatchmaker.setUserId(userEntity.getUserId());
        userRoleMatchmaker.setMatchUserId(matcherUserDataVo.getMatcherUserId());
        userRoleMatchmaker.setCreateTime(LocalDateTime.now());
        userRoleMatchmaker.setStatus(1);
        roleMatchmakerService.save(userRoleMatchmaker);
        return Result.success();
    }

    @Override
    public HashMap<String, Object> getMatcherData(Long userId) {

        HashMap<String, Object> hashMap = new HashMap<>();
        int count = roleMatchmakerService.count(new QueryWrapper<UserRoleMatchmaker>().eq("match_user_id", userId));
        int trendsCount = trendsService.count(new QueryWrapper<Trends>().eq("user_id", userId).eq("release_type", 2));
        hashMap.put("userDataCount", count);
        hashMap.put("trendsCount", trendsCount);


        return hashMap;


    }
}
