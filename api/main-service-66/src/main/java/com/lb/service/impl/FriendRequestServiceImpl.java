package com.lb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lb.base.BaseInfoProperties;
import com.lb.enums.FriendRequestVerifyStatus;
import com.lb.mapper.FriendRequestMapper;
import com.lb.mapper.FriendRequestMapperCustom;
import com.lb.pojo.FriendRequest;
import com.lb.pojo.bo.NewFriendRequestBO;
import com.lb.pojo.vo.NewFriendsVO;
import com.lb.service.FriendRequestService;
import com.lb.utils.PagedGridResult;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @Title: FriendRequestServiceImpl
 * @Author Wood
 * @Package com.lb.service.impl
 * @Date 2025/8/26 19:58
 * @description:
 */
@Service
public class FriendRequestServiceImpl extends BaseInfoProperties implements FriendRequestService {
    @Resource
    private FriendRequestMapper friendRequestMapper;
    @Resource
    private FriendRequestMapperCustom friendRequestMapperCustom;

    @Transactional
    @Override
    public void addNewRequest(NewFriendRequestBO friendRequestBO) {
        // 先删除以前的记录
        QueryWrapper<FriendRequest> deleteWrapper = new QueryWrapper<FriendRequest>()
                     .eq("my_id",friendRequestBO.getFriendId())
                     .eq("friend_id",friendRequestBO.getFriendId());

        friendRequestMapper.delete(deleteWrapper);

        // 再新增记录
        FriendRequest pendingFriendRequest = new FriendRequest();

        BeanUtils.copyProperties(friendRequestBO,pendingFriendRequest);

        pendingFriendRequest.setVerifyStatus(FriendRequestVerifyStatus.WAIT.type);
        pendingFriendRequest.setRequestTime(LocalDateTime.now());

        friendRequestMapper.insert(pendingFriendRequest);
    }

    @Override
    public PagedGridResult queryNewFriendList(String userId,
                                              Integer page,
                                              Integer pageSize) {
        Map<String,Object> map = new HashMap<>();
        map.put("mySelfId",userId);

        Page<NewFriendsVO> pageInfo = new Page<>(page,pageSize);
        friendRequestMapperCustom.queryNewFriendList(pageInfo,map);

        return setterPagedGridPlus(pageInfo);
    }
}













