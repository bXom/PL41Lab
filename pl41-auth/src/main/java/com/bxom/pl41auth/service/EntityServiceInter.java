package com.bxom.pl41auth.service;

import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;

public interface EntityServiceInter {
    User entityRegisterUser(EntityRegisterUserDTO user);
}
