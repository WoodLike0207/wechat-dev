package com.lb.controller;


import com.lb.tasks.SMSTask;
import com.lb.utils.SMSSender;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * @Title: HelloController
 * @Author Wood
 * @Package com.lb.controller
 * @Date 2025/8/23 13:46
 * @description:
 */
@RestController
@RequestMapping("a")
@Slf4j
public class HelloController {
    @Resource
    private SMSTask smsTask;

    @GetMapping("hello")
    public Object hello(){
        return "hello world";
    }

    @GetMapping("sms")
    public Object sms() throws IOException {
        //String s = SMSSender.sendSMS("6379", "13546027504");

        return "s";
    }

    @GetMapping("smsTask")
    public Object smsTask() throws IOException {
        String s = SMSSender.sendSMS("6379", "13546027504");
        log.info("异步任务中发送的验证码为: {}",6379);
        return "smsTask OK";
    }
}
