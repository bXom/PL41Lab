package com.bxom.pl41auth.service;

import com.bxom.pl41utils.models.Entity;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.vo.UserLoginVO;

public interface EntityServiceInter {
    User entityRegisterUser(EntityRegisterUserDTO user);

    Entity addEntityByGuestUser(EntityInsertDTO entity, UserLoginVO user);
}
