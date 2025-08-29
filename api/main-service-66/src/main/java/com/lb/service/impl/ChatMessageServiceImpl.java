package com.lb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lb.base.BaseInfoProperties;
import com.lb.mapper.ChatMessageMapper;
import com.lb.pojo.ChatMessage;
import com.lb.pojo.netty.ChatMsg;
import com.lb.service.ChatMessageService;
import com.lb.utils.PagedGridResult;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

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

    @Override
    public PagedGridResult queryChatMsgList(String senderId, String receiverId, Integer page, Integer pageSize) {
        Page<ChatMessage> pageInfo = new Page<>(page,pageSize);
        QueryWrapper<ChatMessage> queryWrapper = new QueryWrapper<ChatMessage>()
                .or(qw -> qw.eq("sender_id",senderId)
                        .eq("receiver_id",receiverId))
                .or(qw -> qw.eq("sender_id",receiverId)
                        .eq("receiver_id",senderId))
                .orderByDesc("chat_time");

        chatMessageMapper.selectPage(pageInfo,queryWrapper);
        List<ChatMessage> list = pageInfo.getRecords();
        List<ChatMessage> msgList = list.stream().sorted(
                Comparator.comparing(ChatMessage::getChatTime)
        ).collect(Collectors.toList());

        pageInfo.setRecords(msgList);

        return setterPagedGridPlus(pageInfo);
    }

    @Transactional
    @Override
    public void updateMsgSignRead(String msgId) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setId(msgId);
        chatMessage.setIsRead(true);

        chatMessageMapper.updateById(chatMessage);
    }
}
