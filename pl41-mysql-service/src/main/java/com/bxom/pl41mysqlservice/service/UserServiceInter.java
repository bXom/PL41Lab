package com.bxom.pl41mysqlservice.service;

import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41mysqlservice.module.UserExample;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.vo.UserLoginVO;

import java.util.List;

public interface UserServiceInter {
    User registerAsGuest(UserRegisterGuestUserDTO user);

    UserLoginVO loginByAccount(UserLoginDTO user);

    UserLoginVO loginByPhone(UserLoginDTO user);

    UserLoginVO loginByEntity(String entityUuid);

    List<User> searchByExample(UserExample example);

    UserLoginVO updateUserLoginRecord(String uuid, String ip);

    UserLoginVO changeUserRole2EntityAdmin(String userUuid, String entityUuid);
}
