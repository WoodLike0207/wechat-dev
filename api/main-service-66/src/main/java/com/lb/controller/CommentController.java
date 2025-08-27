package com.lb.controller;

import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
import com.lb.pojo.bo.CommentBO;
import com.lb.pojo.vo.CommentVO;
import com.lb.service.CommentService;
import com.lb.service.FriendCircleService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Title: CommentController
 * @Author Wood
 * @Package com.lb.controller
 * @Date 2025/8/27 19:31
 * @description:
 */
@RestController
@RequestMapping("comment")
public class CommentController extends BaseInfoProperties {
    @Resource
    private CommentService commentService;

    @PostMapping("create")
    public GraceJSONResult create(@RequestBody CommentBO commentBO,
                                  HttpServletRequest request){
        CommentVO commentVO = commentService.createComment(commentBO);

        return GraceJSONResult.ok(commentVO);
    }

    @PostMapping("query")
    public GraceJSONResult query(String friendCircleId){
        List<CommentVO> commentVOS = commentService.queryAll(friendCircleId);
        return GraceJSONResult.ok(commentVOS);
    }

    @PostMapping("delete")
    public GraceJSONResult delete(String commentUserId, String commentId, String friendCircleId){
        if (StringUtils.isBlank(commentId)
            || StringUtils.isBlank(commentUserId)
            || StringUtils.isBlank(friendCircleId)){
            return GraceJSONResult.error();
        }

        commentService.deleteComment(commentUserId,commentId,friendCircleId);

        return GraceJSONResult.ok();
    }

}
