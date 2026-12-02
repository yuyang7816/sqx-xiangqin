package com.sqx.modules.userCertification.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.exception.MatchInsertUserDataException;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.app.utils.VerifyIdCardUtils;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.userCertification.dao.UserCertificationDao;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import com.sqx.modules.userRoleMatchmaker.entity.UserRoleMatchmaker;
import com.sqx.modules.userRoleMatchmaker.service.UserRoleMatchmakerService;
import com.sqx.modules.utils.IdCardUtil;
import com.sqx.modules.utils.SenInfoCheckUtil;
import net.sf.jsqlparser.expression.operators.relational.Between;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 实名认证 服务实现类
 *
 * @author wuChang
 * @since 2023-09-08
 */
@Service
public class UserCertificationServiceImpl extends ServiceImpl<UserCertificationDao, UserCertification> implements IUserCertificationService {
    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private UserRoleMatchmakerService roleMatchmakerService;


    public void setUserBaseInfo(String idNumber, Long userId, String realName) {
        UserEntity userEntity = userService.getById(userId);
        //年龄
        int genderNum = Integer.parseInt(idNumber.substring(idNumber.length() - 2, idNumber.length() - 1));
        if (genderNum % 2 == 0) {
            //女
            userEntity.setSex(2);
        } else {
            //男
            userEntity.setSex(1);
        }
        String birthdayString = idNumber.substring(6, 14);
        int year = Integer.parseInt(birthdayString.substring(0, 4));

        int month = Integer.parseInt(birthdayString.substring(4, 6));

        int day = Integer.parseInt(birthdayString.substring(6, 8));

        LocalDate birthday = LocalDate.of(year, month, day);
        int years = Period.between(birthday, LocalDate.now()).getYears();
        //年龄
        userEntity.setAge(years);
        userEntity.setUserType(1);
        //真实姓名
        userEntity.setRealName(realName);
        //生日
        userEntity.setBirthday(birthday);
        userService.updateById(userEntity);
    }

    @Override
    public Result saveUserCertification(UserCertification userCertification) {
        if (userCertification.getAuthType() == null) {
            // 默认用户实名认证
            userCertification.setAuthType(1);
        }
        // 前端可能传 id=""，Jackson 偶发映射异常值时统一按新增处理
        if (userCertification.getId() != null && userCertification.getId() <= 0) {
            userCertification.setId(null);
        }
        if (StringUtils.isBlank(userCertification.getRealName())) {
            return Result.error("请输入真实姓名");
        }
        if (StringUtils.isBlank(userCertification.getIdNumber())) {
            return Result.error("请输入身份证号码");
        }
        UserEntity userEntity = userService.getById(userCertification.getUserId());
        if (userEntity == null) {
            return Result.error("用户不存在");
        }
        UserCertification certification = baseMapper.selectOne(new QueryWrapper<UserCertification>()
                .eq("user_id", userCertification.getUserId())
                .eq("auth_type", userCertification.getAuthType())
                .last("limit 1"));
        if (certification != null && Objects.equals(certification.getStatus(), 1)) {
            throw new MatchInsertUserDataException("当前账号实名认证已通过,无法再次提交");

        }
        if (certification != null && Objects.equals(certification.getIsSubmit(), 1)) {
            throw new MatchInsertUserDataException("当前账号无法再提交");
        }
        // 已有待审记录时走更新，避免重复插入
        if (certification != null && userCertification.getId() == null) {
            userCertification.setId(certification.getId());
        }
        QueryWrapper<UserCertification> wrapper = new QueryWrapper<UserCertification>().eq("id_number", userCertification.getIdNumber());
        if (userCertification.getId() != null) {
            wrapper.ne("id", userCertification.getId());
        }
        wrapper.last("limit 1");
        UserCertification oldUserCertification = baseMapper.selectOne(wrapper);
        if (oldUserCertification != null) {
            throw new MatchInsertUserDataException("身份证号已经被绑定");
        } else {
            // 身份证合法性校验（原先条件写反，导致合法号码也返回 500）
            if (!IdCardUtil.isValidCard(userCertification.getIdNumber())) {
                return Result.error("身份证号码不合法,请重新输入");
            }

            CommonInfo autoAudit = commonInfoService.findOne(331);
            String value = autoAudit != null ? autoAudit.getValue() : null;
            if ("2".equals(value)) {
                String result = VerifyIdCardUtils.verifyIdCard(userCertification.getIdNumber(), userCertification.getRealName());
                if ("ok".equals(result)) {
                    userCertification.setStatus(1);
                    if (StringUtils.isNotBlank(userEntity.getOpenId())) {
                        List<String> msgList = new ArrayList<>();
                        msgList.add("实名认证");
                        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                        msgList.add(fmt.format(LocalDateTime.now()));
                        msgList.add("审核已通过");
                        msgList.add("审核已通过,如有问题请联系管理员");
                        CommonInfo one = commonInfoService.findOne(292);
                        msgList.add(fmt.format(LocalDateTime.now()));
                        if (one != null && StringUtils.isNotBlank(one.getValue())) {
                            SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), one.getValue(), msgList, 1);
                        }
                    }
                    MessageInfo messageInfo = new MessageInfo();
                    messageInfo.setContent("您的实名认证审核已通过");
                    messageInfo.setTitle("审核通知");
                    messageInfo.setState(String.valueOf(6));
                    messageInfo.setUserName(userEntity.getUserName());
                    messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
                    messageInfo.setCreateAt(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                    messageInfo.setIsSee("0");
                    messageService.saveBody(messageInfo);

                    if (StringUtils.isNotEmpty(userEntity.getClientid())) {
                        userService.pushToSingle("审核通知", "您的实名认证审核已通过", userEntity.getClientid());
                    }
                } else {
                    return Result.error(result);
                }
            } else {
                userCertification.setStatus(0);
            }

            //写入基本信息
            setUserBaseInfo(userCertification.getIdNumber(), userCertification.getUserId(), userCertification.getRealName());
            if (userCertification.getId() != null) {
                return Result.upStatus(baseMapper.updateById(userCertification));
            } else {
                userCertification.setCreateTime(LocalDateTime.now());
                return Result.upStatus(baseMapper.insert(userCertification));
            }
        }
    }

    @Override
    public IPage<UserCertification> getUserCertificationList(Integer page, Integer limit, UserCertification userCertification) {
        Page<UserCertification> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getUserCertificationList(pages, userCertification);
    }

    @Override
    public Result auditorUserCertification(Integer status, Long id, String remark, Integer isSubmit) {
        UserCertification userCertification = baseMapper.selectById(id);
        if (userCertification != null) {
            userCertification.setIsSubmit(isSubmit);
            userCertification.setStatus(status);
            userCertification.setRemark(remark);
            baseMapper.updateById(userCertification);
            UserEntity userEntity = userService.getById(userCertification.getUserId());
            if (userCertification.getAuthType() == 2 && status == 1) {
                userEntity.setIsMatchmaker(2);
            }
            userService.updateById(userEntity);
            if (StringUtils.isNotBlank(userEntity.getOpenId())) {
                List<String> msgList = new ArrayList<>();
                msgList.add("实名认证");
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                msgList.add(fmt.format(userCertification.getCreateTime()));
                if (status == 1) {
                    msgList.add("审核已通过");
                } else {
                    msgList.add("审核未通过");
                }
                String str = "";
                if (remark.length() > 20) {
                    str = remark.substring(0, 16) + "...";
                } else {
                    str = remark;
                }
                CommonInfo one = commonInfoService.findOne(292);
                msgList.add(str);
                msgList.add(fmt.format(LocalDateTime.now()));
                SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), one.getValue(), msgList, 1);
            }
            String content = "";
            MessageInfo messageInfo = new MessageInfo();
            if (userCertification.getStatus() == 1) {
                content = "您的实名认证审核已通过";

            } else {
                content = "您的实名认证审核未通过,请在实名认证页面查看原因";
            }
            messageInfo.setContent(content);
            messageInfo.setTitle("审核通知");
            messageInfo.setState(String.valueOf(6));
            messageInfo.setUserName(userEntity.getUserName());
            messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
            messageInfo.setCreateAt(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
            messageInfo.setIsSee("0");
            messageService.saveBody(messageInfo);

            if (StringUtils.isNotEmpty(userEntity.getClientid())) {
                userService.pushToSingle("审核通知", content, userEntity.getClientid());
            }
            if (status == 1) {
                setUserBaseInfo(userCertification.getIdNumber(), userCertification.getUserId(), userCertification.getRealName());
                return userService.updateById(userEntity) ? Result.success() : Result.error();
            } else if (status == 2) {
                return Result.upStatus(baseMapper.updateById(userCertification));
            } else {
                return Result.error("参数错误");
            }
        } else {
            return Result.error("要审核的信息不存在！");
        }
    }

    @Override
    public Integer getCertificationCount(String date, Integer type) {


        return baseMapper.getCertificationCount(date, type);
    }

    @Override
    public Result setUserMatcher(UserCertification userCertification) {
        UserEntity userEntity = userService.getById(userCertification.getUserId());
        if (userEntity == null) {
            return Result.error("用户不存在");
        }
        if (userEntity.getIsMatchmaker() == 2) {
            return Result.error("当前用户已经是红娘了");
        }
        if (userCertification.getStatus() == 1) {
            userEntity.setIsMatchmaker(2);
            userService.updateById(userEntity);
        }
        if (userCertification.getId() != null) {
            return Result.upStatus(baseMapper.updateById(userCertification));
        } else {
            userCertification.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(userCertification));
        }

    }

    @Override
    public Result cancelUserMatcher(Long id, Integer isDelete) {
        UserCertification userCertification = baseMapper.selectById(id);
        UserEntity userEntity = userService.getById(userCertification.getUserId());
        if (userEntity!=null){
            userEntity.setIsMatchmaker(1);
            userService.updateById(userEntity);
        }
        if (isDelete==1){
            baseMapper.deleteById(id);
        }else {
            userCertification.setStatus(2);
            baseMapper.updateById(userCertification);
        }
        //移除所有被接管的用户
        roleMatchmakerService.remove(new QueryWrapper<UserRoleMatchmaker>().eq("match_user_id", userCertification.getUserId()));
        return Result.success();
    }
}
