package com.lb.controller;

import com.lb.pojo.netty.ChatMsg;
import com.lb.rabbitmq.RabbitMQTestConfig;
import com.lb.utils.JsonUtils;
import jakarta.annotation.Resource;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Title: HelloController
 * @Author Wood
 * @Package com.lb.controller
 * @Date 2025/8/23 13:46
 * @description:
 */
@RestController
@RequestMapping("m")
public class HelloController {

    @GetMapping("hello")
    public Object hello(){
        return "hello world";
    }

    @Resource
    private RabbitTemplate rabbitTemplate;

    @GetMapping("mq")
    public Object mq(){
        ChatMsg chatMsg = new ChatMsg();
        chatMsg.setMsg("hello world~~~");
        String msg = JsonUtils.objectToJson(chatMsg);

        rabbitTemplate.convertAndSend(
                RabbitMQTestConfig.TEST_EXCHANGE,
                RabbitMQTestConfig.ROUTING_KEY_TEST_SEND,
                msg);

        return "ok";
    }
}
