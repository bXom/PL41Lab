package com.bxom.pl41auth.controller;

import com.bxom.pl41auth.service.EntityServiceImpl;
import com.bxom.pl41utils.annotation.LogAnno;
import com.bxom.pl41utils.annotation.UserPermAnno;
import com.bxom.pl41utils.enums.FuncEmitSource;
import com.bxom.pl41utils.enums.FuncPermType;
import com.bxom.pl41utils.models.Entity;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.req.EntityInsertReq;
import com.bxom.pl41utils.models.req.EntityRegisterUserReq;
import com.bxom.pl41utils.models.req.LoginByVerifyCodeReq;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.models.VerifyCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.bxom.pl41utils.enums.FuncEmitSource.OPEN_API;
import static com.bxom.pl41utils.enums.FuncPermType.GUEST_USER;
import static com.bxom.pl41utils.enums.OperateType.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/entity")
public class EntityConImpl implements EntityConInter {
    private final EntityServiceImpl entityServiceImpl;

    @Override
    @LogAnno(title = "注册-主体", operateType = INSERT)
    @UserPermAnno(funcPermType = GUEST_USER, emitSource = OPEN_API)
    @RequestMapping("/signup")
    public ResultInfo<User> entityRegisterUser(@Validated({EntityRegisterUserReq.class}) @RequestBody EntityRegisterUserDTO user) {
        return new ResultInfo<>(entityServiceImpl.entityRegisterUser(user));
    }

    @Override
    @LogAnno(title = "访客用户新增主体", operateType = INSERT)
    @UserPermAnno(funcPermType = GUEST_USER, emitSource = OPEN_API)
    @PostMapping("/user/add")
    public ResultInfo<Entity> addEntityByGuestUser(@Validated({EntityInsertReq.class}) @RequestBody EntityInsertDTO entity,
                                                   UserLoginVO user) {
        return new ResultInfo<>(entityServiceImpl.addEntityByGuestUser(entity, user));
    }

    @Override
    @LogAnno(title = "申请验证码", operateType = OTHER)
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.OPEN_API)
    @PostMapping("/verifyCode")
    public ResultInfo<String> applyVerifyCode(@RequestBody EntityLoginDTO entity) {
        VerifyCode code = entityServiceImpl.applyVerifyCode(entity);
        log.info("code: {}", code);
        return new ResultInfo<>("SUCCESS");
    }

    @Override
    @LogAnno(title = "验证码登录", operateType = SEARCH)
    @UserPermAnno(funcPermType = FuncPermType.GUEST_USER, emitSource = FuncEmitSource.OPEN_API)
    @PostMapping("/login")
    public ResultInfo<UserLoginVO> login(@Validated({LoginByVerifyCodeReq.class}) @RequestBody EntityLoginDTO entity) {
        return new ResultInfo<>(entityServiceImpl.login(entity));
    }
}
