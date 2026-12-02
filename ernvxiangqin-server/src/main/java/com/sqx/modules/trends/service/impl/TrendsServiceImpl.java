package com.sqx.modules.trends.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trends.dao.TrendsDao;
import com.sqx.modules.trends.service.ITrendsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.trends.vo.TrendsVo;
import com.sqx.modules.trendsComment.dao.TrendsCommentDao;
import com.sqx.modules.trendsComment.entity.TrendsComment;
import com.sqx.modules.userData.entity.UserData;
import com.sqx.modules.userData.service.IUserDataService;
import com.sqx.modules.utils.BaiDuUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

/**
 * 用户动态 服务实现类
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Service
public class TrendsServiceImpl extends ServiceImpl<TrendsDao, Trends> implements ITrendsService {
    @Autowired
    private TrendsCommentDao trendsCommentDao;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private IUserDataService userDataService;
    @Override
    public Result saveTrends(Trends trends) {
        // 未显式传状态时默认通过/上架；官方活动可传 0下架 1上架
        if (trends.getStatus() == null) {
            trends.setStatus(1);
        }
        String value = commonInfoService.findOne(332).getValue();
        if ("2".equals(value)) {
            if (StringUtils.isNotBlank(trends.getTrendsContent())) {
                if (BaiDuUtils.auditBaiDuText(trends.getTrendsContent())) {
                    return Result.error("您发布的内容包含敏感词汇");
                }
            }

            if (StringUtils.isNotBlank(trends.getTrendsImage())) {
                if (BaiDuUtils.auditBaiDuImg(trends.getTrendsImage())) {
                    return Result.error("您发布的图片不合规");
                }
            }
        }

        if (trends.getDataId() != null) {
            UserData userData = userDataService.getById(trends.getDataId());
            if (userData == null) {
                return Result.error("用户资料不存在");
            }
        }

        if (trends.getTrendsId() != null) {
            return Result.upStatus(baseMapper.updateById(trends));
        } else {
            trends.setBrowseCount(0);
            trends.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(trends));
        }
    }

    @Override
    public IPage<TrendsVo> getTrendsList(Integer page, Integer limit, Long byUserId, TrendsVo trendsVo) {
        Page<TrendsVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<TrendsVo> trendsList = baseMapper.getTrendsList(pages, byUserId, trendsVo);
        for (TrendsVo record : trendsList.getRecords()) {
            record.setCommentList(trendsCommentDao.getTrendsCommentList(record.getTrendsId()));
            if (record.getReleaseType() == null || Integer.valueOf(1).equals(record.getReleaseType())) {
                record.setUserData(userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", record.getUserId())));
            } else if (record.getDataId() != null) {
                record.setUserData(userDataService.getById(record.getDataId()));
            }

        }
        return trendsList;
    }

    @Override
    public Result deleteTrends(Long userId, Long trendsId) {
        Trends trends = baseMapper.selectById(trendsId);
        if (trends == null) {
            return Result.error("动态不存在");
        }
        if (userId != null) {
            if (!trends.getUserId().equals(userId)) {
                return Result.error("你无权操作");
            }
        }
        //删除动态增加多少曝光值
        int trendsScore = Integer.parseInt(commonInfoService.findOne(318).getValue());
        UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", trends.getUserId()));
        if (userData != null) {
            userDataService.updateUserDataFraction(userData.getDataId(), 2, trendsScore, null, 6);
        }
        trendsCommentDao.delete(new QueryWrapper<TrendsComment>().eq("trends_id", trendsId));
        return Result.upStatus(baseMapper.deleteById(trendsId));

    }

    @Override
    public Result examineTrends(Integer status, Long trendsId, String auditContent) {
        Trends trends = baseMapper.selectById(trendsId);
        if (status == 1) {
            trends.setStatus(1);
            //发布动态增加多少曝光值
            int trendsScore = Integer.parseInt(commonInfoService.findOne(318).getValue());
            //每天发布动态的有效次数(0为不限制次数)
            int validCount = Integer.parseInt(commonInfoService.findOne(323).getValue());
            int dayCount = baseMapper.getDayTrendsCount(trends.getUserId());

            if (validCount == 0 || dayCount < validCount) {
                UserData userData = userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", trends.getUserId()));
                if (userData != null) {
                    userDataService.updateUserDataFraction(userData.getDataId(), 1, trendsScore, null, 5);
                }
            }
        } else {
            trends.setStatus(2);
        }
        trends.setAuditContent(auditContent);
        return Result.upStatus(baseMapper.updateById(trends));


    }

    @Override
    public TrendsVo getTrendsInfo(Long byUserId, Long trendsId) {
        TrendsVo trendsVo = baseMapper.getTrendsInfo(byUserId, trendsId);
        if (byUserId != null && !byUserId.equals(trendsVo.getUserId())) {
            trendsVo.setBrowseCount(trendsVo.getBrowseCount() + 1);
            baseMapper.updateById(trendsVo);
        }
        if (trendsVo.getDataId() != null) {
            trendsVo.setUserData(userDataService.getById(trendsVo.getDataId()));
        }
        trendsVo.setCommentList(trendsCommentDao.getTrendsCommentList(trendsId));
        return trendsVo;
    }

    @Override
    public IPage<TrendsVo> getCareTrendsList(Integer page, Integer limit, Long userId) {

        Page<TrendsVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<TrendsVo> trendsList = baseMapper.getCareTrendsList(pages, userId);
        for (TrendsVo record : trendsList.getRecords()) {
            record.setCommentList(trendsCommentDao.getTrendsCommentList(record.getTrendsId()));
            if (record.getReleaseType() == 1) {
                record.setUserData(userDataService.getOne(new QueryWrapper<UserData>().eq("user_id", record.getUserId())));
            } else {
                record.setUserData(userDataService.getById(record.getDataId()));
            }

        }
        return trendsList;
    }
}
