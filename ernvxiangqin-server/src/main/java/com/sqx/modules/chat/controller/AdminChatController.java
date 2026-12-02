package com.sqx.modules.chat.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.chat.service.ChatConversationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 聊天-管理端（兼容旧版 admin 路径 chat/xxx）
 */
@RestController
@Api(value = "聊天-管理端", tags = {"聊天-管理端"})
@RequestMapping("/chat")
public class AdminChatController {

    @Autowired
    private ChatConversationService chatConversationService;

    @ApiOperation("联系过我的列表")
    @GetMapping("/charMeList")
    public Result charMeList(Integer page, Integer limit, Long userId) {
        if (userId == null) {
            return Result.error("用户id不能为空");
        }
        return Result.success().put("data", chatConversationService.selectChatMePage(page, limit, userId));
    }
}
