package com.bxom.pl41auth.service;

import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.UserLoginDTO;

public interface UserServiceInter {
    User loginByAccount(UserLoginDTO user);

    User loginByPhone(UserLoginDTO user);
}
