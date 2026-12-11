package com.bxom.pl41utils.exception.user;

import lombok.Getter;

/**
 * 用户密码不正确或不符合规范异常类
 *
 * @author ruoyi
 */
@Getter
public class UserPasswordNotMatchException extends UserException {
    private final String account;
    private final String pass;
    private static final long serialVersionUID = 1L;

    public UserPasswordNotMatchException(String account, String pass) {
        super("user.password.not.match", null);
        this.account = account;
        this.pass = pass;
    }
}
