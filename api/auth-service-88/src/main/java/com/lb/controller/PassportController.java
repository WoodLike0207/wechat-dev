package com.lb.controller;


import com.lb.base.BaseInfoProperties;
import com.lb.grace.result.GraceJSONResult;
import com.lb.tasks.SMSTask;
import com.lb.utils.IPUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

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
}
