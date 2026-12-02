package com.sqx.modules.preciseSearch.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.Result;
import com.sqx.modules.preciseSearch.dao.PreciseSearchDao;
import com.sqx.modules.preciseSearch.dao.PreciseSearchFilterDao;
import com.sqx.modules.preciseSearch.dao.PreciseSearchOptionDao;
import com.sqx.modules.preciseSearch.entity.PreciseSearchFilter;
import com.sqx.modules.preciseSearch.entity.PreciseSearchOption;
import com.sqx.modules.preciseSearch.service.PreciseSearchService;
import com.sqx.modules.preciseSearch.vo.PreciseSearchQuery;
import com.sqx.modules.userData.entity.UserData;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PreciseSearchServiceImpl implements PreciseSearchService {

    private static final Map<String, String> KEY_TYPE = new HashMap<String, String>();
    /** 现居地 / 照片 / 注册 由用户端固定控制，不走管理端配置 */
    private static final List<String> CLIENT_ONLY_KEYS = Arrays.asList("location", "photo", "newest");

    static {
        KEY_TYPE.put("age", "range");
        KEY_TYPE.put("height", "range");
        KEY_TYPE.put("income", "multi");
        KEY_TYPE.put("education", "multi");
        KEY_TYPE.put("career", "multi");
        KEY_TYPE.put("hukou", "multi");
        KEY_TYPE.put("house", "multi");
        KEY_TYPE.put("car", "multi");
        KEY_TYPE.put("marriage", "multi");
    }

    @Autowired
    private PreciseSearchFilterDao filterDao;
    @Autowired
    private PreciseSearchOptionDao optionDao;
    @Autowired
    private PreciseSearchDao preciseSearchDao;

    @Override
    public List<PreciseSearchFilter> listForApp() {
        List<PreciseSearchFilter> filters = filterDao.selectList(new QueryWrapper<PreciseSearchFilter>()
                .eq("status", 1)
                .notIn("filter_key", CLIENT_ONLY_KEYS)
                .orderByAsc("sort")
                .orderByAsc("id"));
        attachOptions(filters, true);
        return filters;
    }

    @Override
    public List<PreciseSearchFilter> listForAdmin() {
        List<PreciseSearchFilter> filters = filterDao.selectList(new QueryWrapper<PreciseSearchFilter>()
                .notIn("filter_key", CLIENT_ONLY_KEYS)
                .orderByAsc("sort")
                .orderByAsc("id"));
        attachOptions(filters, false);
        return filters;
    }

    private void attachOptions(List<PreciseSearchFilter> filters, boolean onlyEnabled) {
        if (filters == null || filters.isEmpty()) {
            return;
        }
        for (PreciseSearchFilter filter : filters) {
            QueryWrapper<PreciseSearchOption> wrapper = new QueryWrapper<PreciseSearchOption>()
                    .eq("filter_id", filter.getId())
                    .orderByAsc("sort")
                    .orderByAsc("id");
            if (onlyEnabled) {
                wrapper.eq("status", 1);
            }
            filter.setOptions(optionDao.selectList(wrapper));
        }
    }

    @Override
    public Result saveFilter(PreciseSearchFilter filter) {
        if (filter == null || StringUtils.isBlank(filter.getName())) {
            return Result.error("请填写筛选项名称");
        }
        if (StringUtils.isBlank(filter.getFilterKey()) || !KEY_TYPE.containsKey(filter.getFilterKey())) {
            return Result.error("筛选项类型不正确");
        }
        filter.setFilterType(KEY_TYPE.get(filter.getFilterKey()));
        if (!"extra".equals(filter.getSection())) {
            filter.setSection("main");
        }
        if (filter.getSort() == null) {
            filter.setSort(0);
        }
        if (filter.getStatus() == null) {
            filter.setStatus(1);
        }
        if ("range".equals(filter.getFilterType()) && filter.getRangeMin() != null && filter.getRangeMax() != null
                && filter.getRangeMin() > filter.getRangeMax()) {
            return Result.error("范围最小值不能大于最大值");
        }
        LocalDateTime now = LocalDateTime.now();
        PreciseSearchFilter exists = filterDao.selectOne(new QueryWrapper<PreciseSearchFilter>()
                .eq("filter_key", filter.getFilterKey())
                .last("limit 1"));
        if (filter.getId() == null) {
            if (exists != null) {
                return Result.error("该筛选项已存在");
            }
            filter.setCreateTime(now);
            filter.setUpdateTime(now);
            return Result.upStatus(filterDao.insert(filter));
        }
        if (exists != null && !exists.getId().equals(filter.getId())) {
            return Result.error("该筛选项已存在");
        }
        filter.setUpdateTime(now);
        return Result.upStatus(filterDao.updateById(filter));
    }

    @Override
    public Result saveOption(PreciseSearchOption option) {
        if (option == null || option.getFilterId() == null) {
            return Result.error("请选择所属筛选项");
        }
        PreciseSearchFilter filter = filterDao.selectById(option.getFilterId());
        if (filter == null || !"multi".equals(filter.getFilterType())) {
            return Result.error("只有多选筛选项可以配置选项");
        }
        if (StringUtils.isBlank(option.getLabel())) {
            return Result.error("请填写选项名称");
        }
        if (option.getOptionValue() == null) {
            option.setOptionValue("");
        }
        if (option.getSort() == null) {
            option.setSort(0);
        }
        if (option.getStatus() == null) {
            option.setStatus(1);
        }
        if (Arrays.asList("house", "car", "marriage").contains(filter.getFilterKey())
                && StringUtils.isNotBlank(option.getOptionValue())) {
            try {
                Integer.parseInt(option.getOptionValue());
            } catch (NumberFormatException e) {
                return Result.error("房子、车辆、婚姻的匹配值请填数字：房子/车辆 1有 0无，婚姻 1未婚 2离异 3丧偶");
            }
        }
        if (option.getId() == null) {
            option.setCreateTime(LocalDateTime.now());
            return Result.upStatus(optionDao.insert(option));
        }
        return Result.upStatus(optionDao.updateById(option));
    }

    @Override
    public Result deleteOption(Long id) {
        if (id == null) {
            return Result.error("请选择要删除的选项");
        }
        return Result.upStatus(optionDao.deleteById(id));
    }

    @Override
    public IPage<UserData> search(PreciseSearchQuery query) {
        if (query == null) {
            query = new PreciseSearchQuery();
        }
        int page = query.getPage() == null || query.getPage() < 1 ? 1 : query.getPage();
        int limit = query.getLimit() == null || query.getLimit() < 1 ? 3 : query.getLimit();
        if (limit > 20) {
            limit = 20;
        }
        return preciseSearchDao.search(new Page<UserData>(page, limit), query);
    }
}
