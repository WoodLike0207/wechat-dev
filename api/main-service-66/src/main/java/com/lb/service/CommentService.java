package com.lb.service;

import com.lb.pojo.bo.CommentBO;
import com.lb.pojo.vo.CommentVO;

/**
 * @Title: CommentService
 * @Author Wood
 * @Package com.lb.service
 * @Date 2025/8/27 19:42
 * @description:
 */
public interface CommentService {

    /**
     * 发表评论
     * @param commentBO
     * @return
     */
    public CommentVO createComment(CommentBO commentBO);
}
