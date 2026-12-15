package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41mysqlservice.module.UserExample;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;

import java.util.List;

public interface UserServiceInter {
    User registerAsGuest(UserRegisterGuestUserDTO user);

    User loginByAccount(UserLoginDTO user);

    User loginByPhone(UserLoginDTO user);

    List<User> searchByExample(UserExample example);

    User updateUserLoginRecord(String uuid);
}
