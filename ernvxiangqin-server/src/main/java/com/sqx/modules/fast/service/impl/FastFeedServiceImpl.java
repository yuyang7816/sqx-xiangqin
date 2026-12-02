package com.sqx.modules.fast.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.fast.service.FastFeedService;
import com.sqx.modules.trends.dao.TrendsDao;
import com.sqx.modules.trends.entity.Trends;
import com.sqx.modules.trends.service.ITrendsService;
import com.sqx.modules.trends.vo.TrendsVo;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FastFeedServiceImpl implements FastFeedService {

    /** common_info.type = 官方账号 userId（兼容历史数据） */
    public static final int OFFICIAL_USER_TYPE = 520;
    /** 管理端官方活动发布 */
    public static final int FAST_RELEASE_TYPE = 3;

    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private ITrendsService trendsService;
    @Autowired
    private TrendsDao trendsDao;
    @Autowired
    private UserService userService;

    @Override
    public Long getOfficialUserId() {
        CommonInfo info = commonInfoService.findOne(OFFICIAL_USER_TYPE);
        if (info == null || StringUtils.isBlank(info.getValue())) {
            return null;
        }
        try {
            return Long.parseLong(info.getValue().trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public IPage<TrendsVo> listOfficialFeed(Integer page, Integer limit) {
        Page<TrendsVo> pages = new Page<>(page == null ? 1 : page, limit == null ? 10 : limit);
        TrendsVo query = buildFastQuery();
        query.setStatus(1);
        return trendsDao.getTrendsList(pages, null, query);
    }

    @Override
    public IPage<TrendsVo> adminPage(Integer page, Integer limit, Integer status) {
        Page<TrendsVo> pages = new Page<>(page == null ? 1 : page, limit == null ? 10 : limit);
        TrendsVo query = buildFastQuery();
        if (status != null) {
            query.setStatus(status);
        }
        return trendsDao.getTrendsList(pages, null, query);
    }

    @Override
    public Result saveOfficialFeed(Trends trends) {
        if (trends.getUserId() == null) {
            return Result.error("请选择绑定用户");
        }
        UserEntity user = userService.selectUserById(trends.getUserId());
        if (user == null) {
            return Result.error("绑定用户不存在");
        }
        if (StringUtils.isBlank(trends.getTrendsContent()) && StringUtils.isBlank(trends.getTrendsImage())) {
            return Result.error("请填写内容或上传图片");
        }
        if (trends.getTrendsId() != null) {
            Trends db = trendsService.getById(trends.getTrendsId());
            if (db == null || !isFastFeed(db)) {
                return Result.error("只能修改官方活动");
            }
        }
        // 官方活动：1上架（用户端展示） 0下架；不走审核
        Integer shelfStatus = trends.getStatus();
        if (shelfStatus == null || (shelfStatus != 0 && shelfStatus != 1)) {
            shelfStatus = 1;
        }
        trends.setReleaseType(FAST_RELEASE_TYPE);
        trends.setStatus(shelfStatus);
        trends.setAuditContent(null);
        return trendsService.saveTrends(trends);
    }

    @Override
    public Result updateShelfStatus(Long trendsId, Integer status) {
        if (trendsId == null) {
            return Result.error("参数错误");
        }
        if (status == null || (status != 0 && status != 1)) {
            return Result.error("状态仅支持上架或下架");
        }
        Trends trends = trendsService.getById(trendsId);
        if (trends == null) {
            return Result.error("动态不存在");
        }
        if (!isFastFeed(trends)) {
            return Result.error("只能操作官方活动");
        }
        Trends update = new Trends();
        update.setTrendsId(trendsId);
        update.setStatus(status);
        return Result.upStatus(trendsDao.updateById(update));
    }

    @Override
    public Result deleteOfficialFeed(Long trendsId) {
        Trends trends = trendsService.getById(trendsId);
        if (trends == null) {
            return Result.error("动态不存在");
        }
        if (!isFastFeed(trends)) {
            return Result.error("只能删除官方活动");
        }
        return trendsService.deleteTrends(null, trendsId);
    }

    private TrendsVo buildFastQuery() {
        TrendsVo query = new TrendsVo();
        query.setFastFeed(1);
        query.setOfficialUserId(getOfficialUserId());
        return query;
    }

    private boolean isFastFeed(Trends trends) {
        if (trends == null) {
            return false;
        }
        if (trends.getReleaseType() != null && trends.getReleaseType() == FAST_RELEASE_TYPE) {
            return true;
        }
        Long officialUserId = getOfficialUserId();
        return officialUserId != null && officialUserId.equals(trends.getUserId());
    }
}
