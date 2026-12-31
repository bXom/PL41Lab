package com.bxom.pl41auth.controller;

import com.bxom.pl41utils.models.Entity;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;

public interface EntityConInter {
    ResultInfo<User> entityRegisterUser(EntityRegisterUserDTO user);

    ResultInfo<Entity> addEntityByGuestUser(EntityInsertDTO entity, UserLoginVO user);

    ResultInfo<String> applyVerifyCode(EntityLoginDTO entity);

    ResultInfo<UserLoginVO> login(EntityLoginDTO entity);
}
