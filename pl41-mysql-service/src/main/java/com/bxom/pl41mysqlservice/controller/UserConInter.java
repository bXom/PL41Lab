package com.bxom.pl41mysqlservice.controller;

import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;

public interface UserConInter {
    ResultInfo<User> registerAsGuest(UserRegisterGuestUserDTO user);

    ResultInfo<User> loginByAccount(UserLoginDTO user);

    ResultInfo<User> loginByPhone(UserLoginDTO user);
}
