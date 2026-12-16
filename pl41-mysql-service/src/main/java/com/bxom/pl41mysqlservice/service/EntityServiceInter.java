package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;

public interface EntityServiceInter {
    User entityRegisterUser(EntityRegisterUserDTO user);
}
