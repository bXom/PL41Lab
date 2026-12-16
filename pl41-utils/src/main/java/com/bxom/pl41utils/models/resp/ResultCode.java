package com.bxom.pl41utils.models.resp;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ResultCode {
    ILLEGAL_UUID(10001, "ILLEGAL_UUID"),
    // UserService
    // User
    NOT_LOGIN(11001, "NOT_LOGIN"),
    USER_LOGIN_FAILED(11002, "LOGIN_FAILED"),
    USER_ILLEGAL_PHONE(11010, "ILLEGAL_PHONE"),
    USER_ILLEGAL_USERNAME(11011, "ILLEGAL_USERNAME"),
    USER_ILLEGAL_PASSWORD(11012, "ILLEGAL_PASSWORD"),
    USER_ILLEGAL_SIGN_CODE(11013, "ILLEGAL_SIGN_CODE"),
    // Entity
    ENTITY_ILLEGAL_NAME(11101, "ILLEGAL_ENTITY_NAME"),
    ENTITY_ILLEGAL_CODE(11102, "ILLEGAL_ENTITY_CODE"),

    UNAUTHORIZED(403, "UNAUTHORIZED"),
    NOT_FOUND(HttpStatus.NOT_FOUND.value(), "NOT_FOUND"),
    BAD_REQUEST_MSG(HttpStatus.BAD_REQUEST.value(), "BAD_REQUEST_MSG"),
    SYSTEM_ERROR(HttpStatus.INTERNAL_SERVER_ERROR.value(), "SYSTEM_ERROR"),
    SUCCESS(HttpStatus.OK.value(), "SUCCESS"),
    IS_NULL(HttpStatus.NO_CONTENT.value(), "DATA_IS_NULL");
    // 响应码
    private final int code;
    // 响应信息
    private final String msg;
}