package com.lb.service;

import com.lb.grace.result.GraceJSONResult;
import com.lb.pojo.bo.NewFriendRequestBO;
import com.lb.utils.PagedGridResult;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * @Title: FriendRequestService
 * @Author Wood
 * @Package com.lb.service
 * @Date 2025/8/26 19:56
 * @description: 好友请求 服务类
 */
public interface FriendRequestService {

    /**
     * 新增添加好友的请求
     * @param friendRequestBO
     */
    public void addNewRequest(NewFriendRequestBO friendRequestBO);

    public PagedGridResult queryNewFriendList(String userId,
                                              Integer page,
                                              Integer pageSize);

    /**
     * 通过好友的请求
     * @param friendRequestId
     * @param friendRemark
     */
    public void passNewFriend(String friendRequestId, String friendRemark);
}
