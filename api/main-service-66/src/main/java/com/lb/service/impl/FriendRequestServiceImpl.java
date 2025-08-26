package com.lb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lb.base.BaseInfoProperties;
import com.lb.enums.FriendRequestVerifyStatus;
import com.lb.mapper.FriendRequestMapper;
import com.lb.pojo.FriendRequest;
import com.lb.pojo.bo.NewFriendRequestBO;
import com.lb.service.FriendRequestService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * @Title: FriendRequestServiceImpl
 * @Author Wood
 * @Package com.lb.service.impl
 * @Date 2025/8/26 19:58
 * @description:
 */
public class FriendRequestServiceImpl extends BaseInfoProperties implements FriendRequestService {
    @Resource
    private FriendRequestMapper friendRequestMapper;

    @Transactional
    @Override
    public void addNewRequest(NewFriendRequestBO friendRequestBO) {
        // 先删除以前的记录
        QueryWrapper<FriendRequest> deleteWrapper = new QueryWrapper<>();
        deleteWrapper.eq("my_id",friendRequestBO.getFriendId())
                     .eq("friend_id",friendRequestBO.getFriendId());

        friendRequestMapper.delete(deleteWrapper);

        // 再新增记录
        FriendRequest pendingFriendRequest = new FriendRequest();

        BeanUtils.copyProperties(friendRequestBO,pendingFriendRequest);

        pendingFriendRequest.setVerifyStatus(FriendRequestVerifyStatus.WAIT.type);
        pendingFriendRequest.setRequestTime(LocalDateTime.now());

        friendRequestMapper.insert(pendingFriendRequest);
    }
}
