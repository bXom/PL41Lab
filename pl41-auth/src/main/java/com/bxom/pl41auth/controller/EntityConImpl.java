package com.bxom.pl41auth.controller;

import com.bxom.pl41auth.service.EntityServiceImpl;
import com.bxom.pl41utils.annotation.LogAnno;
import com.bxom.pl41utils.annotation.UserPermAnno;
import com.bxom.pl41utils.models.Entity;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.req.EntityInsertReq;
import com.bxom.pl41utils.models.req.EntityRegisterUserReq;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.bxom.pl41utils.enums.OperateType.INSERT;
import static com.bxom.pl41utils.enums.FuncEmitSource.OPEN_API;
import static com.bxom.pl41utils.enums.FuncPermType.GUEST_USER;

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
}
