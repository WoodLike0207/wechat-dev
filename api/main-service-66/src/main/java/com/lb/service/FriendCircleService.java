package com.lb.service;

import com.lb.pojo.bo.FriendCircleBO;
import com.lb.utils.PagedGridResult;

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

    /**
     * 分页查询朋友圈图文列表
     * @param userId
     * @param page
     * @param pageSize
     * @return
     */
    public PagedGridResult queryList(String userId,
                                     Integer page,
                                     Integer pageSize);

    /**
     * 点赞朋友圈
     * @param friendCircleId
     * @param userId
     */
    public void like(String friendCircleId, String userId);

    /**
     * 取消点赞朋友圈
     * @param friendCircleId
     * @param userId
     */
    public void unLike(String friendCircleId, String userId);
}
