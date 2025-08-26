package com.lb.controller;

import com.lb.grace.result.GraceJSONResult;
import com.lb.pojo.bo.NewFriendRequestBO;
import com.lb.service.FriendRequestService;
import jakarta.annotation.Resource;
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
public class FriendRequestController {
    @Resource
    private FriendRequestService friendRequestService;

    @PostMapping("add")
    public GraceJSONResult add(@RequestBody @Valid NewFriendRequestBO friendRequestBO){
        friendRequestService.addNewRequest(friendRequestBO);

        return GraceJSONResult.ok();
    }
}
