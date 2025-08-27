package com.lb.service;

import com.lb.pojo.FriendCircleLiked;
import com.lb.pojo.bo.FriendCircleBO;
import com.lb.utils.PagedGridResult;

import java.util.List;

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

    /**
     * 查询朋友圈的点赞列表
     * @param friendCircleId
     * @return
     */
    public List<FriendCircleLiked> queryLikedFriends(String friendCircleId);

    /**
     * 判断当前用户是否点赞朋友圈
     * @param friendCircleId
     * @param userId
     * @return
     */
    public boolean doILike(String friendCircleId, String userId);

    /**
     * 删除朋友圈图文数据
     * @param friendCircleId
     * @param userId
     */
    public void delete(String friendCircleId, String userId);
}
