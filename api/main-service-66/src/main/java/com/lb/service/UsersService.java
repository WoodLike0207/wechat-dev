package com.lb.service;

import com.lb.pojo.Users;
import com.lb.pojo.bo.ModifyUserBO;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author WoodLike
 * @since 2025-08-25
 */
public interface UsersService {
    /**
     * 修改用户基本信息
     * @param userBO
     */
    public void modifyUserInfo(ModifyUserBO userBO);

    /**
     * 获得用户信息
     * @param userId
     * @return
     */
    public Users getById(String userId);

    /**
     * 根据微信号（账号）或 手机号进行精确匹配
     * @param queryString
     * @return
     */
    public Users getByWechatNumOrMobile(String queryString);


}
