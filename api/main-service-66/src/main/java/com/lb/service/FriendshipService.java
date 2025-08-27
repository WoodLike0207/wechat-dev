package com.lb.service;

import com.lb.pojo.Friendship;
import jakarta.servlet.http.HttpServletRequest;

/**
 * @Title: FriendshipService
 * @Author Wood
 * @Package com.lb.service
 * @Date 2025/8/27 11:22
 * @description:
 */
public interface FriendshipService {
    /**
     * 获得朋友关系
     * @param myId
     * @param friendId
     * @return
     */
    public Friendship getFriendship(String myId, String friendId);
}
