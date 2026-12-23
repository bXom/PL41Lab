package com.bxom.pl41utils.tools;

import com.bxom.pl41utils.constant.CacheConstants;
import com.bxom.pl41utils.constant.SecurityConstants;
import com.bxom.pl41utils.models.vo.UserLoginVO;
import com.bxom.pl41utils.tools.uuid.IdTools;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class TokenService {
    private final static long TOKEN_EXPIRE_TIME = CacheConstants.EXPIRATION;

    /**
     * 创建令牌
     */
    public void createToken(UserLoginVO userVO) {
        // Jwt存储信息
        Map<String, Object> claimsMap = new HashMap<String, Object>();
        claimsMap.put(SecurityConstants.USER_TOKEN, IdTools.fastUUID());
        claimsMap.put(SecurityConstants.DETAILS_USER_ID, userVO.getUserInfo().getUuid());
        claimsMap.put(SecurityConstants.DETAILS_USERNAME, userVO.getUserInfo().getUsername());
        userVO.withAccessToken(JwtUtils.createToken(claimsMap)).withExpiresIn(TOKEN_EXPIRE_TIME);
    }

}
