package com.lb.controller;

import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
import com.lb.pojo.bo.NewFriendRequestBO;
import com.lb.service.FriendRequestService;
import com.lb.utils.PagedGridResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * @Title: HelloController
 * @Author Wood
 * @Package com.lb.controller
 * @Date 2025/8/23 13:46
 * @description:
 */
@RestController
@RequestMapping("friendRequest")
@Slf4j
public class FriendRequestController extends BaseInfoProperties {
    @Resource
    private FriendRequestService friendRequestService;

    @PostMapping("add")
    public GraceJSONResult add(@RequestBody @Valid NewFriendRequestBO friendRequestBO){
        friendRequestService.addNewRequest(friendRequestBO);

        return GraceJSONResult.ok();
    }

    @PostMapping("queryNew")
    public GraceJSONResult queryNew(HttpServletRequest request,
           @RequestParam(defaultValue = "1" , name = "page") Integer page,
           @RequestParam (defaultValue = "10", name = "pageSize") Integer pageSize){

        String userId = request.getHeader(HEADER_USER_ID);

        PagedGridResult result = friendRequestService.queryNewFriendList(userId, page, pageSize);

        return GraceJSONResult.ok(result);
    }

    @PostMapping("pass")
    public GraceJSONResult pass(String friendRequestId, String friendRemark){
        friendRequestService.passNewFriend(friendRequestId,friendRemark);
        return GraceJSONResult.ok();
    }
}














