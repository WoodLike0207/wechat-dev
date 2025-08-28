package com.lb.controller;

import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
import com.lb.grace.result.ResponseStatusEnum;
import com.lb.pojo.Users;
import com.lb.pojo.bo.ModifyUserBO;
import com.lb.pojo.vo.UsersVO;
import com.lb.service.UsersService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("userinfo")
public class UserController extends BaseInfoProperties {
    @Resource
    private UsersService usersService;

    @PostMapping("modify")
    public GraceJSONResult modify(@RequestBody ModifyUserBO userBO){
        // 修改用户信息
        usersService.modifyUserInfo(userBO);

        // 返回用户最新信息
        UsersVO userInfo = getUserInfo(userBO.getUserId(), true);

        return GraceJSONResult.ok(userInfo);
    }

    private UsersVO getUserInfo(String userId, boolean needToken){
        // 查询获得用户的最新信息
        Users latestUser = usersService.getById(userId);

        UsersVO usersVO = new UsersVO();
        BeanUtils.copyProperties(latestUser,usersVO);

        if (needToken) {
            String uToken = TOKEN_USER_PREFIX + SYMBOL_DOT + UUID.randomUUID();
            // 本方式只能限制用户在一台设备进行登录
            // redis.set(REDIS_USER_TOKEN + ":" + user.getId(), uToken);   // 设置分布式会话
            // 本方式允许用户在多端多设备进行登录
            redis.set(REDIS_USER_TOKEN + ":" + uToken, userId);   // 设置分布式会话
            usersVO.setUserToken(uToken);
        }

        return usersVO;
    }

    @PostMapping("get")
    public GraceJSONResult get(@RequestParam("userId") String userId){
        return GraceJSONResult.ok(getUserInfo(userId,false));
    }

    @PostMapping("updateFace")
    public GraceJSONResult updateFace(@RequestParam("userId") String userId,
                                      @RequestParam("face") String face){
        ModifyUserBO userBO = new ModifyUserBO();
        userBO.setUserId(userId);
        userBO.setFace(face);

        // 修改用户信息
        usersService.modifyUserInfo(userBO);

        UsersVO usersVO = getUserInfo(userBO.getUserId(), true);

        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("updateFriendCircleBg")
    public GraceJSONResult updateFriendCircleBg(
            @RequestParam("userId") String userId,
            @RequestParam("friendCircleBg") String friendCircleBg) {

        ModifyUserBO userBO = new ModifyUserBO();
        userBO.setUserId(userId);
        userBO.setFriendCircleBg(friendCircleBg);

        // 修改用户信息
        usersService.modifyUserInfo(userBO);

        // 返回最新用户信息
        UsersVO usersVO = getUserInfo(userBO.getUserId(), true);

        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("updateChatBg")
    public GraceJSONResult updateChatBg(
            @RequestParam("userId") String userId,
            @RequestParam("chatBg") String chatBg) {

        ModifyUserBO userBO = new ModifyUserBO();
        userBO.setUserId(userId);
        userBO.setChatBg(chatBg);

        // 修改用户信息
        usersService.modifyUserInfo(userBO);

        // 返回最新用户信息
        UsersVO usersVO = getUserInfo(userBO.getUserId(), true);

        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("queryFriend")
    public GraceJSONResult queryFriend(String queryString, HttpServletRequest request){
        if (StringUtils.isBlank(queryString)){
            return GraceJSONResult.error();
        }

        Users friend = usersService.getByWechatNumOrMobile(queryString);
        if (friend == null){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.USER_NOT_EXIST_ERROR);
        }

        String myId = request.getHeader(HEADER_USER_ID);
        if (myId.equals(friend.getId())){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.CAN_NOT_ADD_SELF_FRIEND_ERROR);
        }

        return GraceJSONResult.ok(friend);

    }

}
