package com.lb.controller;


import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
import com.lb.grace.result.ResponseStatusEnum;
import com.lb.pojo.Users;
import com.lb.pojo.bo.RegistLoginBO;
import com.lb.pojo.vo.UsersVO;
import com.lb.service.UsersService;
import com.lb.tasks.SMSTask;
import com.lb.utils.IPUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.UUID;

/**
 * @Title: PassportController
 * @Author Wood
 * @Package com.lb.controller
 * @Date 2025/8/23 13:46
 * @description:
 */
@RestController
@RequestMapping("passport")
@Slf4j
public class PassportController extends BaseInfoProperties {
    @Resource
    private SMSTask smsTask;
    @Resource
    private UsersService usersService;

    @PostMapping("getSMSCode")
    public GraceJSONResult smsTask(String mobile, HttpServletRequest request) throws IOException {
        if (StringUtils.isBlank(mobile)){
            return GraceJSONResult.error();
        }

        // 获得用户的手机号/IP
        String userIp = IPUtil.getRequestIp(request);
        // 限制该用户的 手机号/IP 在60秒内只能获得一次验证码
        redis.setnx60s(MOBILE_SMSCODE+":"+userIp,mobile);

        String code = String.valueOf((int) ((Math.random() * 9 + 1) * 100000));
        smsTask.sendSMSInTask(mobile,code);

        // 把验证码存入到redis中，用于后续的登录/注册校验
        redis.set(MOBILE_SMSCODE+":"+mobile,code,30 * 60);

        return GraceJSONResult.ok();
    }

    @PostMapping("regist")
    public GraceJSONResult regist(@RequestBody @Valid RegistLoginBO registLoginBO,
                                  HttpServletRequest request){
        String mobile = registLoginBO.getMobile();
        String code = registLoginBO.getSmsCode();
        String nickname = registLoginBO.getNickname();

        // 1. 从redis中获取验证码校验是否匹配
        String redisCode = redis.get(MOBILE_SMSCODE + ":" + mobile);
        if (StringUtils.isBlank(redisCode) || !redisCode.equalsIgnoreCase(code)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.SMS_CODE_ERROR);
        }

        // 2. 根据mobile查询数据库，如果用户存在，则提示不能重复注册
        Users user = usersService.queryMobileIfExist(mobile);
        if (user == null){
            // 2.1 如果查询数据库中用户为空，则表示用户没有注册过，则需要进行用户信息的入库
            user = usersService.createUsers(mobile,nickname);
        }else {
            return GraceJSONResult.errorCustom(ResponseStatusEnum.USER_ALREADY_EXIST_ERROR);
        }

        // 3. 用户注册成功后，删除redis中的短信验证码使其失效
        redis.del(MOBILE_SMSCODE + ":" + mobile);

        // 4. 设置用户分布式会话，保存用户的token令牌，存储到redis中
        String uToken = TOKEN_USER_PREFIX + SYMBOL_DOT + UUID.randomUUID();
        // 本方式只能限制用户在一台设备进行登录
        // redis.set(REDIS_USER_TOKEN + ":" + user.getId(), uToken);   // 设置分布式会话
        // 本方式允许用户在多端多设备进行登录
        redis.set(REDIS_USER_TOKEN + ":" + uToken, user.getId());   // 设置分布式会话

        // 5. 返回用户数据给前端
        UsersVO usersVO = new UsersVO();
        BeanUtils.copyProperties(user, usersVO);
        usersVO.setUserToken(uToken);

        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("login")
    public GraceJSONResult login(@RequestBody @Valid RegistLoginBO registLoginBO,
                                 HttpServletRequest request){
        String mobile = registLoginBO.getMobile();
        String code = registLoginBO.getSmsCode();

        // 1. 从redis中获得验证码进行校验判断是否匹配
        String redisCode = redis.get(MOBILE_SMSCODE + ":" + mobile);
        if (StringUtils.isBlank(redisCode) || !redisCode.equalsIgnoreCase(code)) {
            return GraceJSONResult.errorCustom(ResponseStatusEnum.SMS_CODE_ERROR);
        }

        // 2. 根据mobile查询数据库
        Users user = usersService.queryMobileIfExist(mobile);
        if (user == null) {
            // 2.1 如果查询数据库中用户为空，则表示用户没有注册过，则返回错误信息
            return GraceJSONResult.errorCustom(ResponseStatusEnum.USER_NOT_EXIST_ERROR);
        }

        // 3. 用户注册成功后，删除redis中的短信验证码使其失效
        redis.del(MOBILE_SMSCODE + ":" + mobile);

        // 4. 设置用户分布式会话，保存用户的token令牌，存储到redis中
        String uToken = TOKEN_USER_PREFIX + SYMBOL_DOT + UUID.randomUUID();
        // 本方式只能限制用户在一台设备进行登录
        // redis.set(REDIS_USER_TOKEN + ":" + user.getId(), uToken);   // 设置分布式会话
        // 本方式允许用户在多端多设备进行登录
        redis.set(REDIS_USER_TOKEN + ":" + uToken, user.getId());   // 设置分布式会话

        // 5. 返回用户数据给前端
        UsersVO usersVO = new UsersVO();
        BeanUtils.copyProperties(user, usersVO);
        usersVO.setUserToken(uToken);

        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("logout")
    public GraceJSONResult logout(@RequestParam String userId,
                                  HttpServletRequest request) throws Exception {
        // 清理用户的分布式会话
        redis.del(REDIS_USER_TOKEN + ":" + userId);
        return GraceJSONResult.ok();
    }
}
