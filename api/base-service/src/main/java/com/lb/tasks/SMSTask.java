package com.lb.tasks;

import com.lb.utils.SMSSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * @Title: SMSTask
 * @Author Wood
 * @Package com.lb
 * @Date 2025/8/25 9:13
 * @description:
 */
@Component
@Slf4j
public class SMSTask {
    @Async
    public void sendSMSInTask(String mobile, String code) throws IOException {
        // SMSSender.sendSMS(code,mobile);
        log.info("异步任务中发送的验证码为: {}",code);
    }
}
