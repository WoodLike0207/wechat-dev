package com.lb.service;

import com.lb.pojo.netty.ChatMsg;

/**
 * @Title: ChatMessageService
 * @Author Wood
 * @Package com.lb.service
 * @Date 2025/8/29 14:55
 * @description:
 */
public interface ChatMessageService {

    /**
     * 保存聊天消息
     * @param chatMsg
     */
    public void saveMsg(ChatMsg chatMsg);
}
