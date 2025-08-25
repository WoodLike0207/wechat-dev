package com.lb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lb.base.BaseInfoProperties;
import com.lb.enums.Sex;
import com.lb.exceptions.GraceException;
import com.lb.grace.result.ResponseStatusEnum;
import com.lb.mapper.UsersMapper;
import com.lb.pojo.Users;
import com.lb.pojo.bo.ModifyUserBO;
import com.lb.service.UsersService;
import com.lb.utils.DesensitizationUtil;
import com.lb.utils.LocalDateUtils;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author WoodLike
 * @since 2025-08-25
 */
@Service
public class UsersServiceImpl extends BaseInfoProperties implements UsersService {
    @Resource
    private UsersMapper usersMapper;


    @Transactional
    @Override
    public void modifyUserInfo(ModifyUserBO userBO) {
        Users pendingUser = new Users();

        String userId = userBO.getUserId();
        if (StringUtils.isBlank(userId))
            GraceException.display(ResponseStatusEnum.USER_INFO_UPDATED_ERROR);

        pendingUser.setId(userId);
        pendingUser.setUpdatedTime(LocalDateTime.now());

        BeanUtils.copyProperties(userBO,pendingUser);

        usersMapper.updateById(pendingUser);
    }

    public Users getById(String userId){
        return usersMapper.selectById(userId);
    }
}
