package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.module.Entity;
import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.vo.UserLoginVO;

public interface EntityServiceInter {
    User entityRegisterUser(EntityRegisterUserDTO user);

    Entity addEntityByGuestUser(EntityInsertDTO entity, UserLoginVO userInfo);

    Entity searchEntityByApplier(EntityLoginDTO entity);

    UserLoginVO login(EntityLoginDTO entity);
}
