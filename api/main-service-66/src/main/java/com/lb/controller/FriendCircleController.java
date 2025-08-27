package com.lb.controller;

import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
import com.lb.pojo.bo.FriendCircleBO;
import com.lb.service.FriendCircleService;
import com.lb.utils.PagedGridResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;


@RestController
@RequestMapping("friendCircle")
public class FriendCircleController extends BaseInfoProperties {
    @Resource
    private FriendCircleService friendCircleService;

    @PostMapping("publish")
    public GraceJSONResult publish(@RequestBody FriendCircleBO friendCircleBO,
                                   HttpServletRequest request){
        String userId = request.getHeader(HEADER_USER_ID);

        friendCircleBO.setUserId(userId);
        friendCircleBO.setPublishTime(LocalDateTime.now());

        friendCircleService.publish(friendCircleBO);

        return GraceJSONResult.ok();
    }

    @PostMapping("queryList")
    public GraceJSONResult queryList(String userId,
            @RequestParam(defaultValue = "1" , name = "page") Integer page,
            @RequestParam (defaultValue = "10", name = "pageSize") Integer pageSize){
        if (StringUtils.isBlank(userId)){
            return GraceJSONResult.error();
        }

        PagedGridResult result = friendCircleService.queryList(userId, page, pageSize);

        return GraceJSONResult.ok(result);
    }

    @PostMapping("like")
    public GraceJSONResult like(String friendCircleId, HttpServletRequest request){
        String userId = request.getHeader(HEADER_USER_ID);
        friendCircleService.like(friendCircleId,userId);

        return GraceJSONResult.ok();
    }

    @PostMapping("unlike")
    public GraceJSONResult unlike(String friendCircleId, HttpServletRequest request){
        String userId = request.getHeader(HEADER_USER_ID);
        friendCircleService.unLike(friendCircleId,userId);

        return GraceJSONResult.ok();
    }
}
