package com.lb.controller;

import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
import com.lb.service.ChatMessageService;
import com.lb.utils.PagedGridResult;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @Title: ChatController
 * @Author Wood
 * @Package com.lb.controller
 * @Date 2025/8/29 16:32
 * @description:
 */
@RestController
@RequestMapping("/chat")
public class ChatController extends BaseInfoProperties {
    @Resource
    private ChatMessageService chatMessageService;

    @PostMapping("getMyUnReadCounts")
    public GraceJSONResult getMyUnReadCounts(String myId){
        Map<Object, Object> map = redis.hgetall(CHAT_MSG_LIST + ":" + myId);
        return GraceJSONResult.ok(map);
    }

    @PostMapping("clearMyUnReadCounts")
    public GraceJSONResult clearMyUnReadCounts(String myId, String oppositeId){
        redis.setHashValue(CHAT_MSG_LIST + ":" + myId,oppositeId,"0");
        return GraceJSONResult.ok();
    }

    @PostMapping("list/{senderId}/{receiverId}")
    public GraceJSONResult list(@PathVariable("senderId") String senderId,
                                @PathVariable("receiverId") String receiverId,
                                Integer page,
                                Integer pageSize){
        if (page == null) page = 1;
        if (pageSize == null) pageSize = 20;

        PagedGridResult result = chatMessageService.queryChatMsgList(senderId, receiverId, page, pageSize);

        return GraceJSONResult.ok(result);
    }

    @PostMapping("signRead/{msgId}")
    public GraceJSONResult signRead(@PathVariable("msgId") String msgId){
        chatMessageService.updateMsgSignRead(msgId);
        return GraceJSONResult.ok();
    }
}
