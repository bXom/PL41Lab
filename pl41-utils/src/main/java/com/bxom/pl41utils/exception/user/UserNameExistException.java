package com.bxom.pl41utils.exception.user;

import lombok.Getter;

/**
 * 用户账号已注册
 */
@Getter
public class UserNameExistException extends UserException {
    private final String username;
    private static final long serialVersionUID = 1L;

    public UserNameExistException(String username) {
        super("user.username.exist", null);
        this.username = username;
    }
}
