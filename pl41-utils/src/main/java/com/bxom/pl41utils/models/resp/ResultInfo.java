package com.bxom.pl41utils.models.resp;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;

@Data
@ToString
@Slf4j
@NoArgsConstructor
public class ResultInfo<T> {
    private Integer code;
    private String msg;
    private String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    private T data;

    /**
     * 响应成功
     *
     * @param data 响应数据
     */
    @SuppressWarnings("unchecked")
    public ResultInfo(T data) {
        this.data = data;
        if (data == null) {
            this.code = ResultCode.IS_NULL.getCode();
            this.msg = ResultCode.IS_NULL.getMsg();
            // 抛异常情况
        } else if (data instanceof LinkedHashMap &&
                ((LinkedHashMap<?, ?>) data).get("error") != null) {
            this.code = ResultCode.SYSTEM_ERROR.getCode();
            this.msg = ResultCode.SYSTEM_ERROR.getMsg();
            this.data = null;
        } else if (data == ResultCode.IS_NULL) {
            this.code = ResultCode.IS_NULL.getCode();
            this.msg = ResultCode.IS_NULL.getMsg();
            this.data = (T) "查询信息为空";
        } else if (data == ResultCode.UNAUTHORIZED) {
            this.code = ResultCode.UNAUTHORIZED.getCode();
            this.msg = ResultCode.UNAUTHORIZED.getMsg();
            this.data = (T) "token失效，请重新登录";
        } else if (data == ResultCode.SYSTEM_ERROR) {
            this.code = ResultCode.SYSTEM_ERROR.getCode();
            this.msg = ResultCode.SYSTEM_ERROR.getMsg();
            this.data = (T) ResultCode.SYSTEM_ERROR.getMsg();
        } else {
            this.code = ResultCode.SUCCESS.getCode();
            this.msg = ResultCode.SUCCESS.getMsg();
        }
    }

    /**
     * 自定义响应结果
     *
     * @param data       响应数据
     * @param resultCode 响应类型
     */
    public ResultInfo(T data, ResultCode resultCode) {
        this.code = resultCode.getCode();
        this.msg = resultCode.getMsg();
        this.data = data;
    }

    /**
     * 自定义响应结果
     *
     * @param resultCode 响应类型
     */
    public ResultInfo(ResultCode resultCode) {
        this.code = resultCode.getCode();
        this.msg = resultCode.getMsg();
        this.data = (T) resultCode.getMsg();
    }
}