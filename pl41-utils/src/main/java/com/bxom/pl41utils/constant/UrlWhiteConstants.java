package com.bxom.pl41utils.constant;

import java.util.Arrays;
import java.util.List;

public class UrlWhiteConstants {
    private UrlWhiteConstants() {
    }

    // entity
    public static final String ENTITY_SIGN_UP = "/auth/entity/signup";
    public static final String ENTITY_APPLY_VERIFY_CODE = "/auth/entity/verifyCode";
    public static final String ENTITY_LOGIN = "/auth/entity/login";
    // user
    public static final String USER_SIGN_UP = "/auth/user/signup";
    public static final String USER_LOGIN_PHONE = "/auth/user/login/phone";
    public static final String USER_LOGIN_ACCOUNT = "/auth/user/login/account";

    public static final List<String> ENTITY_LIST = List.of(ENTITY_SIGN_UP, ENTITY_APPLY_VERIFY_CODE, ENTITY_LOGIN);
    public static final List<String> USER_LIST = Arrays.asList(USER_SIGN_UP, USER_LOGIN_PHONE, USER_LOGIN_ACCOUNT);
}
