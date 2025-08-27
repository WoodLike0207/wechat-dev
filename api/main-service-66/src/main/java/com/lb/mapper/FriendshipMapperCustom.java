package com.lb.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lb.pojo.Friendship;
import com.lb.pojo.vo.ContactsVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 朋友关系表 Mapper 接口
 * </p>
 *
 * @author WoodLike
 * @since 2025-08-25
 */
public interface FriendshipMapperCustom  {
    public List<ContactsVO> queryMyFriends(@Param("paramMap")Map<String,Object> map);
}
