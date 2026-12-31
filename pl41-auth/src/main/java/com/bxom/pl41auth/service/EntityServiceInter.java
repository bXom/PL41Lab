package com.bxom.pl41auth.service;

import com.bxom.pl41utils.models.Entity;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.models.VerifyCode;

public interface EntityServiceInter {
    User entityRegisterUser(EntityRegisterUserDTO user);

    Entity addEntityByGuestUser(EntityInsertDTO entity, UserLoginVO user);

    VerifyCode applyVerifyCode(EntityLoginDTO entity);

    UserLoginVO login(EntityLoginDTO entity);
}
