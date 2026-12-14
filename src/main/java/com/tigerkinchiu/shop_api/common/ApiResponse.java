package com.tigerkinchiu.shop_api.common;

import org.slf4j.MDC;

public record ApiResponse<T>(int code, String message, T data, String traceId) {

    private static String tid() {
        String v = MDC.get("traceId");
        return v == null ? "" : v;      // 返回空串而不是 null，前端拼字符串不会出现 "undefined"
    }

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(0, "OK", data, tid());
    }

    public static ApiResponse<Void> ok() {
        return new ApiResponse<>(0, "OK", null, tid());
    }

    public static <T> ApiResponse<T> fail(ErrorCode ec, String message) {
        return new ApiResponse<>(ec.getCode(), message, null, tid());
    }
}