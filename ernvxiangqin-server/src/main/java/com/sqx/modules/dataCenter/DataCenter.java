package com.sqx.modules.dataCenter;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.scBrowse.service.ScBrowseService;


import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import com.sqx.modules.userData.service.IUserDataService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/app/dataCenter/")
@Api("数据中心")
public class DataCenter {

    @Autowired
    private IUserDataService userDataService;

    @Autowired
    private IUserCertificationService certificationService;



    @GetMapping("/getWaitExamine")
    @ApiOperation("获取待审核的数据")
    public Result getWaitExamine() {
        HashMap<String, Object> hashMap = new HashMap<>();
        int userCount = certificationService.count(new QueryWrapper<UserCertification>().eq("auth_type", 1).eq("status", 0));
        int enterpriseCount = certificationService.count(new QueryWrapper<UserCertification>().eq("auth_type", 2).eq("status", 0));

        hashMap.put("userCount",userCount);
        hashMap.put("enterpriseCount",enterpriseCount);
        return Result.success().put("data", hashMap);
    }

    /**
     * 获取红娘发布的数据
     * @param userId
     * @return
     */
    @Login
    @GetMapping("/getMatcherData")
    @ApiOperation("获取红娘发布的数据")
    public Result getMatcherData(@RequestAttribute Long userId){
        return Result.success().put("data", userDataService.getMatcherData(userId));
    }
}
