package com.bxom.pl41auth.service;

import com.bxom.pl41utils.exception.ParametersException;
import com.bxom.pl41utils.exception.ServiceException;
import com.bxom.pl41utils.exception.entity.EntityCodeExistException;
import com.bxom.pl41utils.exception.entity.EntityNameExistException;
import com.bxom.pl41utils.exception.user.UserNameExistException;
import com.bxom.pl41utils.exception.user.UserPhoneExistException;
import com.bxom.pl41utils.feign.mysql.EntityInter;
import com.bxom.pl41utils.models.Entity;
import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultCode;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.models.VerifyCode;
import com.bxom.pl41utils.tools.JsonConvertUtil;
import com.bxom.pl41utils.tools.VerifyCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class EntityServiceImpl implements EntityServiceInter {
    private static final Pattern PHONE_PATTERN = Pattern.compile("1[3-9]\\d{9}");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern CODE_PATTERN = Pattern.compile("[0-9A-Za-z]{18}");

    private final EntityInter entityInter;
    private final VerifyCodeService verifyCodeService;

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

    @Override
    public VerifyCode applyVerifyCode(EntityLoginDTO entity) {
        if (entity == null) throw new ParametersException("entity", "null");
        String applier;
        if (isValid(entity.getCode(), CODE_PATTERN)) {
            applier = entity.getCode();
            entity.withEmail(null).withPhone(null);
        } else if (isValid(entity.getCode(), PHONE_PATTERN)) {
            applier = entity.getPhone();
            entity.withEmail(null).withCode(null);
        } else if (isValid(entity.getCode(), EMAIL_PATTERN)) {
            applier = entity.getEmail();
            entity.withPhone(null).withCode(null);
        } else {
            throw new ParametersException("entity", entity.toString());
        }
        ResultInfo<?> result = entityInter.searchEntityByApplier(entity);
        if (result.getCode() == ResultCode.SUCCESS.getCode()) {
            Entity searchResult = JsonConvertUtil.jsonToObject(
                    JsonConvertUtil.objectToJson(result.getData()), Entity.class);
            if (searchResult == null) throw new ParametersException("applier", applier);
        } else {
            throw new ParametersException("applier", applier);
        }
        return verifyCodeService.createVerifyCodeAndSaveRedis(new VerifyCode().withApplier(applier));
    }

    @Override
    public UserLoginVO login(EntityLoginDTO entity) {
        if (entity == null) throw new ParametersException("entity", "null");
        String applier;
        if (isValid(entity.getCode(), CODE_PATTERN)) {
            applier = entity.getCode();
            entity.withEmail(null).withPhone(null);
        } else if (isValid(entity.getPhone(), PHONE_PATTERN)) {
            applier = entity.getPhone();
            entity.withEmail(null).withCode(null);
        } else if (isValid(entity.getEmail(), EMAIL_PATTERN)) {
            applier = entity.getEmail();
            entity.withPhone(null).withCode(null);
        } else {
            throw new ParametersException("entity", entity.toString());
        }
        VerifyCode verifyCode = verifyCodeService.getVerifyCodeByApplier(applier);
        if (verifyCode == null || !verifyCode.getVerifyCode().equals(entity.getVerifyCode())) {
            throw new ParametersException("verifyCode", entity.getVerifyCode());
        }
        return toUserLoginVO(entityInter.login(entity), applier);
    }

    private UserLoginVO toUserLoginVO(ResultInfo<?> result, String applier) {
        if (result.getCode() == ResultCode.SUCCESS.getCode()) {
            verifyCodeService.delVerifyCodeByApplier(applier);
            return JsonConvertUtil.jsonToObject(JsonConvertUtil.objectToJson(result.getData()), UserLoginVO.class);
        }
        throw new ServiceException();
    }

    private boolean isValid(String value, Pattern pattern) {
        return value != null && pattern.matcher(value.trim()).matches();
    }
}
