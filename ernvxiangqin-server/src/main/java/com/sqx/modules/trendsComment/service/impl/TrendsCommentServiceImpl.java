package com.sqx.modules.trendsComment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.DateUtils;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trends.service.ITrendsService;
import com.sqx.modules.trendsComment.entity.TrendsComment;
import com.sqx.modules.trendsComment.dao.TrendsCommentDao;
import com.sqx.modules.trendsComment.service.ITrendsCommentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.utils.BaiDuUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 动态评论 服务实现类
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Service
public class TrendsCommentServiceImpl extends ServiceImpl<TrendsCommentDao, TrendsComment> implements ITrendsCommentService {
    @Autowired
    private ITrendsService iTrendsService;
    @Autowired
    private UserService userService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Override
    public Result saveTrendsComment(TrendsComment trendsComment) {
        Trends trends = iTrendsService.getById(trendsComment.getTrendsId());
        if (trends == null || trends.getStatus() != 1) {
            return Result.error("动态已删除");
        }

        String value = commonInfoService.findOne(332).getValue();
        if ("2".equals(value)) {
            if (StringUtils.isNotBlank(trendsComment.getCommentContent())) {
                if (BaiDuUtils.auditBaiDuText(trendsComment.getCommentContent())) {
                    return Result.error("您发布的内容包含敏感词汇");
                }
            }

        }
        if (trendsComment.getCommentId() != null) {
            return Result.upStatus(baseMapper.updateById(trendsComment));
        } else {
            UserEntity userEntity = userService.getById(trendsComment.getUserId());
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setContent("用户" + userEntity.getUserName() + "评论了你的动态" + trends.getTrendsContent());
            messageInfo.setState("9");
            messageInfo.setByUserId(trendsComment.getUserId().toString());
            messageInfo.setUserId(trends.getUserId().toString());
            messageInfo.setCreateAt(DateUtils.format(new Date()));
            messageInfo.setIsSee("0");
            messageService.save(messageInfo);

            trendsComment.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(trendsComment));
        }
    }

    @Override
    public IPage<TrendsComment> getCommentList(Integer page, Integer limit, TrendsComment trendsComment) {

        Page<TrendsComment> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getCommentList(pages,trendsComment);
    }


}
