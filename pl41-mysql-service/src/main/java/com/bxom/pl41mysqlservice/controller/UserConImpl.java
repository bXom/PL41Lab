package com.bxom.pl41mysqlservice.controller;

import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41mysqlservice.service.UserServiceImpl;
import com.bxom.pl41utils.annotation.LogAnno;
import com.bxom.pl41utils.annotation.UserPermAnno;
import com.bxom.pl41utils.enums.FuncEmitSource;
import com.bxom.pl41utils.enums.FuncPermType;
import com.bxom.pl41utils.enums.OperateType;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserConImpl implements UserConInter {
    private final UserServiceImpl userServiceImpl;

    @Override
    @LogAnno(title = "注册-访客", operateType = OperateType.INSERT)
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.FEIGN_API)
    @PostMapping("/signin/guest")
    public ResultInfo<User> registerAsGuest(@RequestBody UserRegisterGuestUserDTO user) {
        return new ResultInfo<>(userServiceImpl.registerAsGuest(user));
    }

    @Override
    @LogAnno(title = "登录-账密", operateType = OperateType.SEARCH)
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.FEIGN_API)
    @PostMapping("/login/account")
    public ResultInfo<UserLoginVO> loginByAccount(@RequestBody UserLoginDTO user) {
        return new ResultInfo<>(userServiceImpl.loginByAccount(user));
    }

    @Override
    @LogAnno(title = "登录-手机验证码", operateType = OperateType.SEARCH)
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.FEIGN_API)
    @PostMapping("/login/phone")
    public ResultInfo<UserLoginVO> loginByPhone(@RequestBody UserLoginDTO user) {
        return new ResultInfo<>(userServiceImpl.loginByPhone(user));
    }
}
