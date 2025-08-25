package com.lb;

import com.lb.controller.interceptor.SMSInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @Title: InterceptorConfig
 * @Author Wood
 * @Package com.lb
 * @Date 2025/8/25 10:48
 * @description:
 */
@Configuration
public class InterceptorConfig implements WebMvcConfigurer {

    @Bean
    public SMSInterceptor smsInterceptor(){
        return new SMSInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
         registry.addInterceptor(smsInterceptor())
                 .addPathPatterns("/passport/getSMSCode");
    }
}
