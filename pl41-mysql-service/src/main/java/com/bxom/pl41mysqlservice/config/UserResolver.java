package com.bxom.pl41mysqlservice.config;

import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.tools.JsonConvertUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static com.bxom.pl41utils.constant.Constants.REQ_HEAD_USER_INFO;

@Component
public class UserResolver implements HandlerMethodArgumentResolver {
    // 判定哪些参数需要执行此解析器
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        // 如果参数类型是 UserVO，则进行解析
        return parameter.getParameterType().equals(UserLoginVO.class);
    }

    // 具体的解析逻辑
    @Override
    public Object resolveArgument(MethodParameter parameter,
                                  ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest,
                                  WebDataBinderFactory binderFactory) throws Exception {

        HttpServletRequest request = webRequest.getNativeRequest(HttpServletRequest.class);
        if (request == null) return null;

        // 获取 Gateway 传入的 Header (假设 Key 为 userInfo)
        String userInfoHeader = request.getHeader(REQ_HEAD_USER_INFO);

        if (userInfoHeader == null || userInfoHeader.isEmpty()) {
            return null;
        }

        // 1. URL 解码 (Gateway 侧应进行 URLEncode 防止特殊字符乱码)
        String decodedJson = new String(Base64.getDecoder().decode(userInfoHeader), StandardCharsets.UTF_8);

        // 2. JSON 反序列化为对象
        return JsonConvertUtil.jsonToObject(decodedJson, UserLoginVO.class);
    }
}