package com.lb.service;

import com.lb.pojo.bo.FriendCircleBO;

/**
 * @Title: FriendCircleService
 * @Author Wood
 * @Package com.lb.service
 * @Date 2025/8/27 15:50
 * @description:
 */
public interface FriendCircleService {

    /**
     * 发布朋友圈图文数据，保存到数据库
     * @param friendCircleBO
     */
    public void publish(FriendCircleBO friendCircleBO);
}
