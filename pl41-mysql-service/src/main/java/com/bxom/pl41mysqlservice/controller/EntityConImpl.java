package com.bxom.pl41mysqlservice.controller;

import com.bxom.pl41mysqlservice.module.Entity;
import com.bxom.pl41mysqlservice.module.User;
import com.bxom.pl41mysqlservice.service.EntityServiceImpl;
import com.bxom.pl41utils.annotation.LogAnno;
import com.bxom.pl41utils.annotation.UserPermAnno;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.bxom.pl41utils.enums.FuncEmitSource.FEIGN_API;
import static com.bxom.pl41utils.enums.FuncEmitSource.OPEN_API;
import static com.bxom.pl41utils.enums.FuncPermType.GUEST_USER;
import static com.bxom.pl41utils.enums.OperateType.INSERT;
import static com.bxom.pl41utils.enums.OperateType.SEARCH;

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

    @Override
    @LogAnno(title = "访客用户新增主体", operateType = INSERT)
    @UserPermAnno(funcPermType = GUEST_USER, emitSource = FEIGN_API)
    @PostMapping("/user/add")
    public ResultInfo<Entity> addEntityByGuestUser(@RequestBody EntityInsertDTO entity, UserLoginVO userInfo) {
        return new ResultInfo<>(entityServiceImpl.addEntityByGuestUser(entity, userInfo));
    }

    @Override
    @LogAnno(title = "根据 applier 查询 entity", operateType = SEARCH)
    @UserPermAnno(funcPermType = GUEST_USER, emitSource = FEIGN_API)
    @PostMapping("/g/applier")
    public ResultInfo<Entity> searchEntityByApplier(@RequestBody EntityLoginDTO entity) {
        return new ResultInfo<>(entityServiceImpl.searchEntityByApplier(entity));
    }

    @Override
    @LogAnno(title = "登录-验证码", operateType = SEARCH)
    @UserPermAnno(funcPermType = GUEST_USER, emitSource = FEIGN_API)
    @PostMapping("/login")
    public ResultInfo<UserLoginVO> login(@RequestBody EntityLoginDTO entity) {
        return new ResultInfo<>(entityServiceImpl.login(entity));
    }
}
