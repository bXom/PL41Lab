package com.bxom.pl41auth.service;

import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUser;

public interface UserServiceInter {
    User registerAsGuest(UserRegisterGuestUser user);

    User loginByAccount(UserLoginDTO user);

    User loginByPhone(UserLoginDTO user);
}
