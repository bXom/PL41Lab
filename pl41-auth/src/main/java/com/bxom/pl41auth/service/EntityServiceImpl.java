package com.bxom.pl41auth.service;

import com.bxom.pl41utils.exception.ServiceException;
import com.bxom.pl41utils.exception.entity.EntityCodeExistException;
import com.bxom.pl41utils.exception.entity.EntityNameExistException;
import com.bxom.pl41utils.exception.user.UserNameExistException;
import com.bxom.pl41utils.exception.user.UserPhoneExistException;
import com.bxom.pl41utils.feign.mysql.EntityInter;
import com.bxom.pl41utils.models.Entity;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultCode;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.tools.JsonConvertUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class EntityServiceImpl implements EntityServiceInter {
    private final EntityInter entityInter;

    @Override
    public User entityRegisterUser(EntityRegisterUserDTO user) {
        ResultInfo<?> result = entityInter.entityRegisterUser(user);
        if (result.getCode() == ResultCode.SUCCESS.getCode()) {
            return JsonConvertUtil.jsonToObject(JsonConvertUtil.objectToJson(result.getData()), User.class);
        } else if (result.getCode() == ResultCode.USER_ILLEGAL_USERNAME.getCode()) {
            throw new UserNameExistException(user.getUsername());
        } else if (result.getCode() == ResultCode.USER_ILLEGAL_PHONE.getCode()) {
            throw new UserPhoneExistException(user.getEntityPhone());
        } else if (result.getCode() == ResultCode.ENTITY_ILLEGAL_NAME.getCode()) {
            throw new EntityNameExistException(user.getEntityName());
        } else if (result.getCode() == ResultCode.ENTITY_ILLEGAL_CODE.getCode()) {
            throw new EntityCodeExistException(user.getEntityCode());
        } else {
            throw new ServiceException();
        }
    }

    @Override
    public Entity addEntityByGuestUser(EntityInsertDTO entity, UserLoginVO user) {
        ResultInfo<?> result = entityInter.addEntityByGuestUser(entity,
                Base64.getEncoder().encodeToString(JsonConvertUtil.objectToJson(user).getBytes(StandardCharsets.UTF_8)));
        if (result.getCode() == ResultCode.SUCCESS.getCode()) {
            return JsonConvertUtil.jsonToObject(JsonConvertUtil.objectToJson(result.getData()), Entity.class);
        } else if (result.getCode() == ResultCode.ENTITY_ILLEGAL_NAME.getCode()) {
            throw new EntityNameExistException(entity.getName());
        } else if (result.getCode() == ResultCode.ENTITY_ILLEGAL_CODE.getCode()) {
            throw new EntityCodeExistException(entity.getCode());
        } else {
            throw new ServiceException();
        }
    }
}
