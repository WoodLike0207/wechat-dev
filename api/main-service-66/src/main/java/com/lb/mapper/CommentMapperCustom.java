package com.lb.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lb.pojo.Comment;
import com.lb.pojo.vo.CommentVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 评论表 Mapper 接口
 * </p>
 *
 * @author WoodLike
 * @since 2025-08-25
 */
public interface CommentMapperCustom {
    public List<CommentVO> queryFriendCircleComments(@Param("paramMap")Map<String,Object> map);
}
