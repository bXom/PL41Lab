package com.bxom.pl41utils.advice;

import com.bxom.pl41utils.exception.ParametersException;
import com.bxom.pl41utils.exception.entity.EntityCodeExistException;
import com.bxom.pl41utils.exception.entity.EntityNameExistException;
import com.bxom.pl41utils.exception.user.UserNameExistException;
import com.bxom.pl41utils.exception.user.UserPasswordNotMatchException;
import com.bxom.pl41utils.exception.user.UserPhoneExistException;
import com.bxom.pl41utils.models.resp.ResultCode;
import com.bxom.pl41utils.models.resp.ResultInfo;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ExceptionControllerAdvice {

    /**
     * 入参数错误
     */
    @ExceptionHandler(ParametersException.class)
    public Object ParametersExceptionHandler(ParametersException e) {
        e.printStackTrace();
        return new ResultInfo<>("入参错误: " + e.getKey() + "[" + e.getVal() +
                "]", ResultCode.BAD_REQUEST_MSG);
    }

    /**
     * 登录失败
     */
    @ExceptionHandler(UserPasswordNotMatchException.class)
    public Object UserPasswordNotMatchExceptionHandler(UserPasswordNotMatchException e) {
        e.printStackTrace();
        return new ResultInfo<>("登录失败: account[" + e.getAccount() +
                "], pass[" + e.getPass() + "]", ResultCode.USER_LOGIN_FAILED);
    }

    /**
     * 注册失败-用户账号已注册
     */
    @ExceptionHandler(UserNameExistException.class)
    public Object UserNameExistExceptionHandler(UserNameExistException e) {
        e.printStackTrace();
        return new ResultInfo<>("注册失败，用户账号已注册: username[" + e.getUsername() + "]", ResultCode.USER_ILLEGAL_USERNAME);
    }

    /**
     * 注册失败-手机号已注册
     */
    @ExceptionHandler(UserPhoneExistException.class)
    public Object UserPhoneExistExceptionHandler(UserPhoneExistException e) {
        e.printStackTrace();
        return new ResultInfo<>("注册失败，手机号已注册: phone[" + e.getPhone() + "]", ResultCode.USER_ILLEGAL_PHONE);
    }

    /**
     * 注册失败-主体名已注册
     */
    @ExceptionHandler(EntityNameExistException.class)
    public Object EntityNameExistExceptionHandler(EntityNameExistException e) {
        e.printStackTrace();
        return new ResultInfo<>("注册失败，主体名已注册: name[" + e.getName() + "]", ResultCode.ENTITY_ILLEGAL_NAME);
    }

    /**
     * 注册失败-主体编码已注册
     */
    @ExceptionHandler(EntityCodeExistException.class)
    public Object EntityCodeExistExceptionHandler(EntityCodeExistException e) {
        e.printStackTrace();
        return new ResultInfo<>("注册失败，主体编码已注册: code[" + e.getCode() + "]", ResultCode.ENTITY_ILLEGAL_CODE);
    }

    /**
     * 校验异常 @valid
     * 包含：BindException, MethodArgumentNotValidException
     *
     * @param e BindException
     */
    @ExceptionHandler(value = {BindException.class, MethodArgumentNotValidException.class})
    public Object bindExceptionHandler(BindException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        List<String> errorList = new ArrayList<>();
        for (FieldError error : fieldErrors) {
            errorList.add(error.getDefaultMessage());
        }
        LinkedHashMap<String, Object> errorMap = new LinkedHashMap<>(16);
        errorMap.put("errorList", errorList);
        errorMap.put("errorMsg", "校验异常(ValidException)");
        return new ResultInfo<>(errorMap, ResultCode.BAD_REQUEST_MSG);
    }

    /**
     * 单个参数校验抛出的异常。
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public Object constraintViolationExceptionHandler(ConstraintViolationException e) {
        e.getCause().printStackTrace();
        Set<ConstraintViolation<?>> constraintViolations = e.getConstraintViolations();
        List<String> errorList = constraintViolations.stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.toList());
        LinkedHashMap<String, Object> errorMap = new LinkedHashMap<>(16);
        errorMap.put("errorList", errorList);
        errorMap.put("errorMsg", "校验异常(ValidException)");
        return new ResultInfo<>(errorMap, ResultCode.BAD_REQUEST_MSG);
    }

    /**
     * 捕捉请求数据格式异常
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Object httpMessageNotReadableExceptionHandler(HttpMessageNotReadableException e) {
        e.printStackTrace();
        LinkedHashMap<String, Object> errorMap = new LinkedHashMap<>(16);
        errorMap.put("errorList", "请求数据无效");
        errorMap.put("errorMsg", "校验异常(ValidException)");
        return new ResultInfo<>(errorMap, ResultCode.BAD_REQUEST_MSG);
    }
}
