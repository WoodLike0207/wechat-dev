package com.lb.controller;

import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
import com.lb.pojo.FriendCircle;
import com.lb.pojo.FriendCircleLiked;
import com.lb.pojo.bo.FriendCircleBO;
import com.lb.pojo.vo.CommentVO;
import com.lb.pojo.vo.FriendCircleVO;
import com.lb.service.CommentService;
import com.lb.service.FriendCircleService;
import com.lb.utils.PagedGridResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("friendCircle")
public class FriendCircleController extends BaseInfoProperties {
    @Resource
    private FriendCircleService friendCircleService;
    @Resource
    private CommentService commentService;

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

        List<FriendCircleVO> list = (List<FriendCircleVO>) result.getRows();
        for (FriendCircleVO f : list) {
            String friendCircleId = f.getFriendCircleId();

            List<FriendCircleLiked> likeds = friendCircleService.queryLikedFriends(friendCircleId);
            f.setLikedFriends(likeds);

            boolean res = friendCircleService.doILike(friendCircleId, userId);
            f.setDoILike(res);

            List<CommentVO> commentVOS = commentService.queryAll(friendCircleId);
            f.setCommentList(commentVOS);
        }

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

    @PostMapping("likedFriends")
    public GraceJSONResult likedFriends(String friendCircleId,
                                        HttpServletRequest request) {
        List<FriendCircleLiked> likedList =
                friendCircleService.queryLikedFriends(friendCircleId);
        return GraceJSONResult.ok(likedList);
    }

    @PostMapping("delete")
    public GraceJSONResult delete(String friendCircleId,
                                  HttpServletRequest request) {

        String userId = request.getHeader(HEADER_USER_ID);
        friendCircleService.delete(friendCircleId, userId);

        return GraceJSONResult.ok();
    }
}
