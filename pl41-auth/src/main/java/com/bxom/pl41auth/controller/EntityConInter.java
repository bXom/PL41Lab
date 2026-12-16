package com.bxom.pl41auth.controller;

import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;

public interface EntityConInter {
    ResultInfo<User> entityRegisterUser(EntityRegisterUserDTO user);
}
