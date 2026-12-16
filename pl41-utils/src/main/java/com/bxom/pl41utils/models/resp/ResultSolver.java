package com.bxom.pl41utils.models.resp;

import com.bxom.pl41utils.exception.ServiceException;
import com.bxom.pl41utils.tools.JsonConvertUtil;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ResultSolver {
    private ResultSolver() {
    }

    private static final List<Integer> ERR_CODE_ARR = Arrays.asList(ResultCode.ILLEGAL_UUID.getCode(),
            ResultCode.USER_ILLEGAL_PASSWORD.getCode(), ResultCode.USER_ILLEGAL_PHONE.getCode(),
            ResultCode.ENTITY_ILLEGAL_CODE.getCode(), ResultCode.ENTITY_ILLEGAL_NAME.getCode(),
            ResultCode.BAD_REQUEST_MSG.getCode(),
            ResultCode.USER_ILLEGAL_SIGN_CODE.getCode(), ResultCode.USER_LOGIN_FAILED.getCode());

    /**
     * 解析 serviceInter 响应结果
     *
     * @param resultInfo 响应结果
     * @param clazz      目标解析类
     * @param <T>        目标解析类
     * @return 解析类集合
     */
    public static <T> List<T> getResponseData(ResultInfo<?> resultInfo, Class<T> clazz) {
        if (parseStatus(resultInfo)) {
            Object responseData = resultInfo.getData();
            if (responseData instanceof List) {
                return JsonConvertUtil.jsonToObjList(
                        JsonConvertUtil.objectToJson(responseData),
                        clazz);
            } else {
                return Collections.singletonList(JsonConvertUtil.jsonToObject(
                        JsonConvertUtil.objectToJson(responseData), clazz));
            }
        } else {
            return Collections.emptyList();
        }
    }

    public static <T> T getData(ResultInfo<T> resultInfo) {
        if (parseStatus(resultInfo)) {
            return resultInfo.getData();
        } else {
            return null;
        }
    }

    public static <T> List<T> getDataList(ResultInfo<List<T>> resultInfo) {
        if (parseStatus(resultInfo)) {
            return resultInfo.getData();
        } else {
            return Collections.emptyList();
        }
    }

    public static boolean parseStatus(ResultInfo<?> resultInfo) {
        int resultStatus = resultInfo.getCode();
        if (resultStatus == ResultCode.SUCCESS.getCode()) {
            return true;
        } else if (resultStatus == ResultCode.IS_NULL.getCode()) {
            return false;
        }
        throw new ServiceException(resultInfo.getMsg());
    }

}