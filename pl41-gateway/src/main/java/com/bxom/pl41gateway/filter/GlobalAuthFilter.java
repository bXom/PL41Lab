package com.bxom.pl41gateway.filter;

import com.bxom.pl41utils.models.resp.ResultCode;
import com.bxom.pl41utils.models.resp.ResultInfo;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.tools.HttpUtil;
import com.bxom.pl41utils.tools.JsonConvertUtil;
import com.bxom.pl41utils.tools.JwtUtils;
import com.bxom.pl41utils.tools.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;

import static com.bxom.pl41utils.constant.Constants.REQ_HEAD_USER_INFO;
import static com.bxom.pl41utils.constant.SecurityConstants.*;
import static com.bxom.pl41utils.constant.UrlWhiteConstants.ENTITY_LIST;
import static com.bxom.pl41utils.constant.UrlWhiteConstants.USER_LIST;

@Component
@RequiredArgsConstructor
public class GlobalAuthFilter implements GlobalFilter, Ordered {
    private final TokenService tokenService;

    /**
     * Process the Web request and (optionally) delegate to the next {@code GatewayFilter}
     * through the given {@link GatewayFilterChain}.
     *
     * @param exchange the current server exchange
     * @param chain    provides a way to delegate to the next filter
     * @return {@code Mono<Void>} to indicate when request processing is complete
     */
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest req = exchange.getRequest();
        String reqUrl = req.getURI().getPath();
        // 1. 验证白名单地址
        if (checkUrl(reqUrl)) return chain.filter(exchange);
        // 2.1 验证令牌
        Map<String, String> headersMap = HttpUtil.parseHeader(req.getHeaders());
        if (headersMap.containsKey(ACCESS_TOKEN)) {
            // 解析请求头的 token 得到 userKey
            String userKey = JwtUtils.getUserToken(headersMap.get(ACCESS_TOKEN));
            // 通过 userKey 查询 redis 中存储的 UserLoginVO
            UserLoginVO user = tokenService.getUserLoginVOByUserToken(userKey);
            ServerHttpRequest newReq = req.mutate()
                    .header(REQ_HEAD_USER_INFO, Base64.getEncoder().encodeToString(
                            JsonConvertUtil.objectToJson(user).getBytes(StandardCharsets.UTF_8)))
                    .header(DETAILS_USER_ID, user.getUserInfo().getUuid())
                    .header(USER_TOKEN, headersMap.get(USER_TOKEN))
                    .build();
            return chain.filter(exchange.mutate().request(newReq).build());
        }
        return invalidAuth(exchange, "token or context&signKey is null is null");
    }

    /**
     * 验证白名单链接
     *
     * @param reqUrl 请求地址
     * @return 返回是否白名单
     */
    private boolean checkUrl(String reqUrl) {
        for (String url : ENTITY_LIST) {
            if (reqUrl.contains(url)) return true;
        }
        for (String url : USER_LIST) {
            if (reqUrl.contains(url)) return true;
        }
        return false;
    }

    /**
     * 权限无效构造返回结果
     *
     * @param serverWebExchange serverWebExchange
     * @return 无权限的响应
     */
    private Mono<Void> invalidAuth(ServerWebExchange serverWebExchange, String errorMsg) {
        LinkedHashMap<String, Object> errorMap = new LinkedHashMap<>(16);
        errorMap.put("errorMsg", errorMsg);
        ResultInfo<LinkedHashMap<String, Object>> returnMsg = new ResultInfo<>(errorMap, ResultCode.BAD_REQUEST_MSG);
        // 无权限
        serverWebExchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        DataBuffer buffer = serverWebExchange.getResponse().bufferFactory()
                .wrap(JsonConvertUtil.objectToJson(returnMsg).getBytes(StandardCharsets.UTF_8));
        ServerHttpResponse response = serverWebExchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        response.getHeaders().add("Content-Type", "application/json;charset=UTF-8");
        return response.writeWith(Mono.just(buffer));
    }

    /**
     * Get the order value of this object.
     * <p>Higher values are interpreted as lower priority. As a consequence,
     * the object with the lowest value has the highest priority (somewhat
     * analogous to Servlet {@code load-on-startup} values).
     * <p>Same order values will result in arbitrary sort positions for the
     * affected objects.
     *
     * @return the order value
     * @see #HIGHEST_PRECEDENCE
     * @see #LOWEST_PRECEDENCE
     */
    @Override
    public int getOrder() {
        return 0;
    }
}
