package com.bxom.pl41mysqlservice.controller;

import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;

public interface UserConInter {
    ResultInfo<User> registerAsGuest(UserRegisterGuestUserDTO user);

    ResultInfo<UserLoginVO> loginByAccount(UserLoginDTO user);

    ResultInfo<UserLoginVO> loginByPhone(UserLoginDTO user);
}
