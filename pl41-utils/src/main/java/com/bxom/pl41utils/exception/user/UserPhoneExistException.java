package com.bxom.pl41utils.exception.user;

import lombok.Getter;

/**
 * 用户手机号已注册
 */
@Getter
public class UserPhoneExistException extends UserException {
    private final String phone;
    private static final long serialVersionUID = 1L;

    public UserPhoneExistException(String phone) {
        super("user.phone.exist", null);
        this.phone = phone;
    }
}
