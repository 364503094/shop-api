package com.tigerkinchiu.shop_api.common;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
    OK(0, "成功", HttpStatus.OK),
    USERNAME_EXISTS(1001, "用户名已被占用", HttpStatus.CONFLICT),
    EMAIL_EXISTS(1002, "邮箱已被注册", HttpStatus.CONFLICT),
    BAD_CREDENTIALS(1003, "账号或密码错误", HttpStatus.UNAUTHORIZED),
    ACCOUNT_LOCKED(1004, "账号已被锁定", HttpStatus.LOCKED),
    TOKEN_INVALID(1005, "凭证无效或已过期", HttpStatus.UNAUTHORIZED),
    TOO_MANY_REQUESTS(1006, "操作过于频繁", HttpStatus.TOO_MANY_REQUESTS),
    FORBIDDEN(1007, "没有访问权限", HttpStatus.FORBIDDEN),
    ROLE_IN_USE(1008, "角色仍被用户引用", HttpStatus.CONFLICT),
    CODE_INVALID(1009, "验证码无效或已过期", HttpStatus.BAD_REQUEST),
    VALIDATION_FAILED(1010, "参数校验失败", HttpStatus.BAD_REQUEST),
    NOT_FOUND(1011, "资源不存在", HttpStatus.NOT_FOUND),
    SERVER_ERROR(2001, "服务异常，请稍后重试", HttpStatus.INTERNAL_SERVER_ERROR);

    private final int code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(int code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

    public int getCode() { return code; }
    public String getMessage() { return message; }
    public HttpStatus getStatus() { return status; }
}