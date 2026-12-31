package com.bxom.pl41auth.controller;

import com.bxom.pl41auth.service.UserServiceImpl;
import com.bxom.pl41utils.annotation.LogAnno;
import com.bxom.pl41utils.annotation.UserPermAnno;
import com.bxom.pl41utils.enums.FuncEmitSource;
import com.bxom.pl41utils.enums.FuncPermType;
import com.bxom.pl41utils.enums.OperateType;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.req.LoginByPwdReq;
import com.bxom.pl41utils.models.req.LoginByVerifyCodeReq;
import com.bxom.pl41utils.models.req.RegisterAsGuestReq;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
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
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.OPEN_API)
    @PostMapping(value = "/signup/guest")
    public ResultInfo<User> registerAsGuest(@Validated({RegisterAsGuestReq.class}) @RequestBody UserRegisterGuestUserDTO user) {
        return new ResultInfo<>(userServiceImpl.registerAsGuest(user));
    }

    @Override
    @LogAnno(title = "登录-账密", operateType = OperateType.SEARCH)
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.OPEN_API)
    @PostMapping(value = "/login/account")
    public ResultInfo<UserLoginVO> loginByAccount(@Validated({LoginByPwdReq.class}) @RequestBody UserLoginDTO user) {
        return new ResultInfo<>(userServiceImpl.loginByAccount(user));
    }

    @Override
    @LogAnno(title = "登录-手机验证码", operateType = OperateType.SEARCH)
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.OPEN_API)
    @PostMapping(value = "/login/phone")
    public ResultInfo<UserLoginVO> loginByPhone(@Validated({LoginByVerifyCodeReq.class}) @RequestBody UserLoginDTO user) {
        return new ResultInfo<>(userServiceImpl.loginByPhone(user));
    }
}
