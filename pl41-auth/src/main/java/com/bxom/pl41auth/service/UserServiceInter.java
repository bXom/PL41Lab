package com.bxom.pl41auth.service;

import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.vo.UserLoginVO;

public interface UserServiceInter {
    User registerAsGuest(UserRegisterGuestUserDTO user);

    UserLoginVO loginByAccount(UserLoginDTO user);

    UserLoginVO loginByPhone(UserLoginDTO user);
}
