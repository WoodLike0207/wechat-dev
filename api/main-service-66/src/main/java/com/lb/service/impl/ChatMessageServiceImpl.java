package com.lb.service.impl;

import com.lb.base.BaseInfoProperties;
import com.lb.mapper.ChatMessageMapper;
import com.lb.pojo.ChatMessage;
import com.lb.pojo.netty.ChatMsg;
import com.lb.service.ChatMessageService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Title: ChatMessageServiceImpl
 * @Author Wood
 * @Package com.lb.service.impl
 * @Date 2025/8/29 14:57
 * @description:
 */
@Service
public class ChatMessageServiceImpl extends BaseInfoProperties implements ChatMessageService {
    @Resource
    private ChatMessageMapper chatMessageMapper;

    @Transactional
    @Override
    public void saveMsg(ChatMsg chatMsg) {
        ChatMessage message = new ChatMessage();

        BeanUtils.copyProperties(chatMsg,message);

        message.setId(chatMsg.getMsgId());

        chatMessageMapper.insert(message);

        String receiverId = chatMsg.getReceiverId();
        String senderId = chatMsg.getSenderId();

        // 通过redis累加信息接收者的对应记录
        redis.incrementHash(CHAT_MSG_LIST + ":" + receiverId, senderId, 1);
    }
}
