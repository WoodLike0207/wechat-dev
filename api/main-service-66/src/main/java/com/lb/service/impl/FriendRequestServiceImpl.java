package com.lb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lb.base.BaseInfoProperties;
import com.lb.enums.FriendRequestVerifyStatus;
import com.lb.enums.YesOrNo;
import com.lb.mapper.FriendRequestMapper;
import com.lb.mapper.FriendRequestMapperCustom;
import com.lb.mapper.FriendshipMapper;
import com.lb.pojo.FriendRequest;
import com.lb.pojo.Friendship;
import com.lb.pojo.bo.NewFriendRequestBO;
import com.lb.pojo.vo.NewFriendsVO;
import com.lb.service.FriendRequestService;
import com.lb.utils.PagedGridResult;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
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
    @Resource
    private FriendshipMapper friendshipMapper;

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

    @Transactional
    @Override
    public void passNewFriend(String friendRequestId, String friendRemark) {
        FriendRequest friendRequest = getSingle(friendRequestId);
        String mySelfId = friendRequest.getFriendId();
        String myFriendId = friendRequest.getMyId();

        // 创建双方的好友关系
        LocalDateTime nowTime = LocalDateTime.now();
        Friendship friendshipSelf = new Friendship();
        friendshipSelf.setMyId(mySelfId);
        friendshipSelf.setFriendId(myFriendId);
        friendshipSelf.setFriendRemark(friendRemark);
        friendshipSelf.setIsBlack(YesOrNo.NO.type);
        friendshipSelf.setIsMsgIgnore(YesOrNo.NO.type);
        friendshipSelf.setCreatedTime(nowTime);
        friendshipSelf.setUpdatedTime(nowTime);

        Friendship friendshipOpposite = new Friendship();
        friendshipOpposite.setMyId(myFriendId);
        friendshipOpposite.setFriendId(mySelfId);
        friendshipOpposite.setFriendRemark(friendRequest.getFriendRemark());
        friendshipOpposite.setIsBlack(YesOrNo.NO.type);
        friendshipOpposite.setIsMsgIgnore(YesOrNo.NO.type);
        friendshipOpposite.setCreatedTime(nowTime);
        friendshipOpposite.setUpdatedTime(nowTime);

        friendshipMapper.insert(friendshipSelf);
        friendshipMapper.insert(friendshipOpposite);

        // A通过B的请求之后，需要把双方的好友请求记录都设置为“通过”
        friendRequest.setVerifyStatus(FriendRequestVerifyStatus.SUCCESS.type);
        friendRequestMapper.updateById(friendRequest);

        // 还有一种情况，A添加B，B没有通过，所以A发出的好友请求过期了；
        // 但是，过期后，B向A发起好友请求，所以B被A通过后，那么两边的请求都应该“通过”
        QueryWrapper<FriendRequest> updateWrapper = new QueryWrapper<FriendRequest>()
                .eq("my_id", myFriendId)
                .eq("friend_id", mySelfId);
        FriendRequest requestOpposite = new FriendRequest();
        requestOpposite.setVerifyStatus(FriendRequestVerifyStatus.SUCCESS.type);
        friendRequestMapper.update(requestOpposite, updateWrapper);
    }

    private FriendRequest getSingle(String friendRequestId) {
        return friendRequestMapper.selectById(friendRequestId);
    }
}













