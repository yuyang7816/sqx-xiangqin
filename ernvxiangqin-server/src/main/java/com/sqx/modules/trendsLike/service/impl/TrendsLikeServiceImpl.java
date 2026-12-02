package com.sqx.modules.trendsLike.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.DateUtils;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trends.service.ITrendsService;
import com.sqx.modules.trendsLike.entity.TrendsLike;
import com.sqx.modules.trendsLike.dao.TrendsLikeDao;
import com.sqx.modules.trendsLike.service.ITrendsLikeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 动态点赞 服务实现类
 *
 * @author wuChang
 * @since 2023-09-27
 */
@Service
public class TrendsLikeServiceImpl extends ServiceImpl<TrendsLikeDao, TrendsLike> implements ITrendsLikeService {
    @Autowired
    private ITrendsService trendsService;
    @Autowired
    private UserService userService;
    @Autowired
    private MessageService messageService;

    @Override
    public Result saveTrendsLike(TrendsLike trendsLike) {
        Trends trends = trendsService.getById(trendsLike.getTrendsId());
        if (trends == null) {
            return Result.error("动态不存在");
        }
        TrendsLike selectOne = baseMapper.selectOne(new QueryWrapper<>(trendsLike));
        if (selectOne == null) {
            trendsLike.setCreateTime(LocalDateTime.now());
            UserEntity userEntity = userService.getById(trends.getUserId());
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setContent("用户" + userEntity.getUserName() + "点赞了你的动态" + trends.getTrendsContent());
            messageInfo.setState("7");
            messageInfo.setByUserId(trendsLike.getUserId().toString());
            messageInfo.setUserId(trends.getUserId().toString());
            messageInfo.setCreateAt(DateUtils.format(new Date()));
            messageInfo.setIsSee("0");
            messageService.save(messageInfo);
            return Result.upStatus(baseMapper.insert(trendsLike));
        } else {
            return Result.upStatus(baseMapper.delete(new QueryWrapper<>(trendsLike)));
        }

    }

}
