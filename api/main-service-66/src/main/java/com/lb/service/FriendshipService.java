package com.lb.service;

import com.lb.pojo.Friendship;
import com.lb.pojo.vo.ContactsVO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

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


    /**
     * 查询我的好友列表（通讯录）
     * @param myId
     * @return
     */
    public List<ContactsVO> queryMyFriends(String myId);
}
