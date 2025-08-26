package com.lb.api.feign;

import com.lb.grace.result.GraceJSONResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Title: UserInfoMicroServiceFeign
 * @Author Wood
 * @Package com.lb.api.feign
 * @Date 2025/8/26 11:40
 * @description:
 */
@FeignClient(value = "main-service")
public interface UserInfoMicroServiceFeign {
    @PostMapping("/userinfo/updateFace")
    public GraceJSONResult updateFace(@RequestParam("userId") String userId,
                                      @RequestParam("face") String face);
}
