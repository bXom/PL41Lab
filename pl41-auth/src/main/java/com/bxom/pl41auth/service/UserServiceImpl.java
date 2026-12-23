package com.bxom.pl41auth.service;

import com.bxom.pl41utils.exception.ServiceException;
import com.bxom.pl41utils.exception.user.UserNameExistException;
import com.bxom.pl41utils.exception.user.UserPasswordNotMatchException;
import com.bxom.pl41utils.exception.user.UserPhoneExistException;
import com.bxom.pl41utils.feign.mysql.UserInter;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.resp.ResultCode;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.tools.JsonConvertUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserServiceInter {
    private final UserInter mysqlUserInter;

    @Override
    public User registerAsGuest(UserRegisterGuestUserDTO user) {
        ResultInfo<?> result = mysqlUserInter.registerAsGuest(user);
        if (result.getCode() == ResultCode.SUCCESS.getCode()) {
            return JsonConvertUtil.jsonToObject(JsonConvertUtil.objectToJson(result.getData()), User.class);
        } else if (result.getCode() == ResultCode.USER_ILLEGAL_PHONE.getCode()) {
            throw new UserPhoneExistException(user.getPhone());
        } else if (result.getCode() == ResultCode.USER_ILLEGAL_USERNAME.getCode()) {
            throw new UserNameExistException(user.getUsername());
        } else {
            throw new ServiceException();
        }
    }

    @Override
    public UserLoginVO loginByAccount(UserLoginDTO user) {
        ResultInfo<?> result = mysqlUserInter.loginByAccount(user);
        if (result.getCode() == ResultCode.SUCCESS.getCode()) {
            return JsonConvertUtil.jsonToObject(JsonConvertUtil.objectToJson(result.getData()), UserLoginVO.class);
        } else if (result.getCode() == ResultCode.USER_LOGIN_FAILED.getCode()) {
            throw new UserPasswordNotMatchException(user.getUsername(), user.getPassword());
        } else {
            throw new ServiceException();
        }
    }

    @Override
    public UserLoginVO loginByPhone(UserLoginDTO user) {
        ResultInfo<?> result = mysqlUserInter.loginByPhone(user);
        if (result.getCode() == ResultCode.SUCCESS.getCode()) {
            return JsonConvertUtil.jsonToObject(JsonConvertUtil.objectToJson(result.getData()), UserLoginVO.class);
        } else if (result.getCode() == ResultCode.USER_LOGIN_FAILED.getCode()) {
            throw new UserPasswordNotMatchException(user.getPhone(), user.getPassword());
        } else {
            throw new ServiceException();
        }
    }
}
