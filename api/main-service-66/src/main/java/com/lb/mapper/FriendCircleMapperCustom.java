package com.lb.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lb.pojo.FriendCircle;
import com.lb.pojo.vo.FriendCircleVO;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * <p>
 * 朋友圈表 Mapper 接口
 * </p>
 *
 * @author WoodLike
 * @since 2025-08-25
 */
public interface FriendCircleMapperCustom {
    public Page<FriendCircleVO> queryFriendCircleList(@Param("page") Page<FriendCircleVO> page,
                                                      @Param("paramMap")Map<String,Object> map);
}
