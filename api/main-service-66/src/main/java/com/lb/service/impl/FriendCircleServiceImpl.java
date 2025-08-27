package com.lb.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lb.base.BaseInfoProperties;
import com.lb.mapper.FriendCircleMapper;
import com.lb.mapper.FriendCircleMapperCustom;
import com.lb.pojo.FriendCircle;
import com.lb.pojo.bo.FriendCircleBO;
import com.lb.pojo.vo.FriendCircleVO;
import com.lb.service.FriendCircleService;
import com.lb.utils.PagedGridResult;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * @Title: FriendCircleServiceImpl
 * @Author Wood
 * @Package com.lb.service.impl
 * @Date 2025/8/27 15:54
 * @description:
 */
@Service
public class FriendCircleServiceImpl extends BaseInfoProperties implements FriendCircleService {
    @Resource
    private FriendCircleMapper friendCircleMapper;
    @Resource
    private FriendCircleMapperCustom friendCircleMapperCustom;

    @Override
    public void publish(FriendCircleBO friendCircleBO) {
        FriendCircle pendingFriendCircle = new FriendCircle();

        BeanUtils.copyProperties(friendCircleBO,pendingFriendCircle);

        friendCircleMapper.insert(pendingFriendCircle);
    }

    @Override
    public PagedGridResult queryList(String userId,
                                     Integer page,
                                     Integer pageSize) {
        Map<String,Object> map = new HashMap<>();
        map.put("userId",userId);

        // 设置分页参数
        Page<FriendCircleVO> pageInfo = new Page<>(page,pageSize);
        friendCircleMapperCustom.queryFriendCircleList(pageInfo, map);

        return setterPagedGridPlus(pageInfo);
    }
}
