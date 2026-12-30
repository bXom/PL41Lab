package com.bxom.pl41utils.tools;

import com.bxom.pl41utils.constant.CacheConstants;
import com.bxom.pl41utils.constant.SecurityConstants;
import com.bxom.pl41utils.constant.TokenConstants;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.redis.RedisService;
import com.bxom.pl41utils.tools.uuid.IdTools;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class TokenService {
    private final static long TOKEN_EXPIRE_TIME = CacheConstants.EXPIRATION;
    private final static String ACCESS_TOKEN = CacheConstants.LOGIN_TOKEN_KEY;
    private final RedisService redisService;

    /**
     * 创建令牌
     */
    public void createToken(UserLoginVO userVO) {
        // Jwt存储信息
        Map<String, Object> claimsMap = new HashMap<String, Object>();
        String userToken = IdTools.fastUUID();
        claimsMap.put(SecurityConstants.USER_TOKEN, userToken);
        claimsMap.put(SecurityConstants.DETAILS_USER_ID, userVO.getUserInfo().getUuid());
        claimsMap.put(SecurityConstants.DETAILS_USERNAME, userVO.getUserInfo().getUsername());
        userVO.withAccessToken(JwtUtils.createToken(claimsMap)).withExpiresIn(TOKEN_EXPIRE_TIME);
        redisService.setCacheObject(getTokenKey(userToken), userVO, TOKEN_EXPIRE_TIME, TimeUnit.MINUTES);
    }

    /**
     * 获取用户身份信息
     *
     * @return 用户信息
     */
    public UserLoginVO getUserLoginVOByUserToken(String userToken) {
        return getUserLoginVO(getUserToken(userToken));
    }

    /**
     * token 去除前缀
     */
    public static String getUserToken(String userToken) {
        // 如果前端设置了令牌前缀，则裁剪掉前缀
        if (StringTools.isNotEmpty(userToken) && userToken.startsWith(TokenConstants.PREFIX)) {
            userToken = userToken.replaceFirst(TokenConstants.PREFIX, "");
        }
        return userToken;
    }

    /**
     * 由 redis 获取用户身份信息
     *
     * @return 用户信息
     */
    public UserLoginVO getUserLoginVO(String userToken) {
        UserLoginVO user = null;
        if (StringTools.isNotEmpty(userToken)) {
            user = redisService.getCacheObject(getTokenKey(userToken), UserLoginVO.class);
            return user;
        }
        return user;
    }

    private String getTokenKey(String token) {
        return ACCESS_TOKEN + token;
    }

}
