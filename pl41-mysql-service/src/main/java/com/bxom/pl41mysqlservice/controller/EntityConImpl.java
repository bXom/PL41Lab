package com.bxom.pl41mysqlservice.controller;

import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41mysqlservice.service.EntityServiceImpl;
import com.bxom.pl41utils.annotation.LogAnno;
import com.bxom.pl41utils.annotation.UserPermAnno;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.bxom.pl41utils.enums.FuncEmitSource.FEIGN_API;
import static com.bxom.pl41utils.enums.FuncPermType.GUEST_USER;
import static com.bxom.pl41utils.enums.OperateType.INSERT;

@RestController
@RequiredArgsConstructor
@RequestMapping("/entity")
public class EntityConImpl implements EntityConInter {
    private final EntityServiceImpl entityServiceImpl;

    @Override
    @LogAnno(title = "注册-主体", operateType = INSERT)
    @UserPermAnno(funcPermType = GUEST_USER, emitSource = FEIGN_API)
    @PostMapping("/signin")
    public ResultInfo<User> entityRegisterUser(@RequestBody EntityRegisterUserDTO user) {
        return new ResultInfo<>(entityServiceImpl.entityRegisterUser(user));
    }
}
