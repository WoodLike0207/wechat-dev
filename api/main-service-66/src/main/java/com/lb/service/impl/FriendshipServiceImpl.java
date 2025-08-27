package com.lb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lb.base.BaseInfoProperties;
import com.lb.mapper.FriendshipMapper;
import com.lb.pojo.FriendRequest;
import com.lb.pojo.Friendship;
import com.lb.service.FriendshipService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

/**
 * @Title: FriendshipServiceImpl
 * @Author Wood
 * @Package com.lb.service.impl
 * @Date 2025/8/27 11:23
 * @description:
 */
@Service
public class FriendshipServiceImpl extends BaseInfoProperties implements FriendshipService {
    @Resource
    private FriendshipMapper friendshipMapper;

    @Override
    public Friendship getFriendship(String myId, String friendId) {
        QueryWrapper queryWrapper = new QueryWrapper<FriendRequest>()
                .eq("my_id", myId)
                .eq("friend_id", friendId);

        return friendshipMapper.selectOne(queryWrapper);
    }
}
