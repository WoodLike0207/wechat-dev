package com.lb.controller;

import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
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
}
