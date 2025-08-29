package com.lb.service;

import com.lb.pojo.netty.ChatMsg;
import com.lb.utils.PagedGridResult;
import org.springframework.web.bind.annotation.PathVariable;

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

    /**
     * 查询聊天信息列表
     * @param senderId
     * @param receiverId
     * @param page
     * @param pageSize
     * @return
     */
    public PagedGridResult queryChatMsgList(String senderId,
                                            String receiverId,
                                            Integer page,
                                            Integer pageSize);

    /**
     * 标记语音聊天的签收已读
     * @param msgId
     */
    public void updateMsgSignRead(String msgId);
}
