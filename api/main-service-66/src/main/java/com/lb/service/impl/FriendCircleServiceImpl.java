package com.lb.service.impl;

import com.lb.mapper.FriendCircleMapper;
import com.lb.pojo.FriendCircle;
import com.lb.pojo.bo.FriendCircleBO;
import com.lb.service.FriendCircleService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
 * @Title: FriendCircleServiceImpl
 * @Author Wood
 * @Package com.lb.service.impl
 * @Date 2025/8/27 15:54
 * @description:
 */
@Service
public class FriendCircleServiceImpl implements FriendCircleService {
    @Resource
    private FriendCircleMapper friendCircleMapper;

    @Override
    public void publish(FriendCircleBO friendCircleBO) {
        FriendCircle pendingFriendCircle = new FriendCircle();

        BeanUtils.copyProperties(friendCircleBO,pendingFriendCircle);

        friendCircleMapper.insert(pendingFriendCircle);
    }
}
