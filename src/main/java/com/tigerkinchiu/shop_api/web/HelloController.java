package com.tigerkinchiu.shop_api.web;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tigerkinchiu.shop_api.common.ApiResponse;
import com.tigerkinchiu.shop_api.common.BusinessException;
import com.tigerkinchiu.shop_api.common.ErrorCode;

import java.time.Instant;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api")
public class HelloController {
    private static final Logger log = LoggerFactory.getLogger(HelloController.class);

    @GetMapping("/hello")
    public Map<String, Object> hello() {
        log.info("hello called");

        return Map.of(
                "status", "ok",
                "service", "shop-api",
                "time", Instant.now().toString()
        );
    }

    /* 增加一个hello2接口测试验证ApiResponse */
    @GetMapping("/hello2")
    public ApiResponse<Map<String, Object>> hello2() {
        log.info("hello called");
        return ApiResponse.ok(Map.of(
                "status", "ok",
                "service", "shop-api",
                "time", Instant.now().toString()
        ));
    }
    /** 临时端点，验证异常处理链路，M2 之后删掉 */
    @GetMapping("/boom")
    public ApiResponse<Void> boom() {
        throw new BusinessException(ErrorCode.NOT_FOUND, "这是故意抛的");
    }
}