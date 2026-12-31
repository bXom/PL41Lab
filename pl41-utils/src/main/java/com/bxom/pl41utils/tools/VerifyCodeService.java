package com.bxom.pl41utils.tools;

import com.bxom.pl41utils.constant.CacheConstants;
import com.bxom.pl41utils.models.VerifyCode;
import com.bxom.pl41utils.redis.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class VerifyCodeService {
    private final static long VERIFY_CODE_EXPIRE_TIME = CacheConstants.VERIFY_CODE_EXPIRATION;
    private final static String VERIFY_CODE_KEY = CacheConstants.VERIFY_CODE_KEY;
    private final static int VERIFY_CODE_LENGTH = 4;
    private final static String VERIFY_CODE_CHARACTERS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    private final SecureRandom secureRandom = new SecureRandom();
    private final RedisService redisService;

    /**
     * 创建 verifyCode
     */
    public VerifyCode createVerifyCodeAndSaveRedis(VerifyCode verifyCode) {
        verifyCode.withVerifyCode(generateVerifyCode()).withCreateTime(new Date()).withExpireIn(VERIFY_CODE_EXPIRE_TIME);
        redisService.setCacheObject(getVerifyCodeKey(verifyCode.getApplier()), verifyCode, VERIFY_CODE_EXPIRE_TIME, TimeUnit.MINUTES);
        return verifyCode;
    }

    /**
     * 生成四位数字和英文字符组成的随机验证码。
     *
     * @return 四位随机验证码
     */
    public String generateVerifyCode() {
        StringBuilder verifyCode = new StringBuilder(VERIFY_CODE_LENGTH);
        for (int i = 0; i < VERIFY_CODE_LENGTH; i++) {
            int index = secureRandom.nextInt(VERIFY_CODE_CHARACTERS.length());
            verifyCode.append(VERIFY_CODE_CHARACTERS.charAt(index));
        }
        return verifyCode.toString();
    }

    /**
     * 获取 VerifyCodeVO
     *
     * @return VerifyCode
     */
    public VerifyCode getVerifyCodeByApplier(String applier) {
        return getVerifyCode(applier);
    }

    /**
     * 由 redis 获取 VerifyCode
     *
     * @return VerifyCode
     */
    private VerifyCode getVerifyCode(String applier) {
        if (StringTools.isNotEmpty(applier)) {
            return redisService.getCacheObject(getVerifyCodeKey(applier), VerifyCode.class);
        }
        return null;
    }

    private String getVerifyCodeKey(String applier) {
        return VERIFY_CODE_KEY + applier;
    }

    /**
     * 根据 applier 删除 VerifyCode 记录
     */
    public void delVerifyCodeByApplier(String applier) {
        if (StringTools.isNotEmpty(applier)) {
            redisService.deleteObject(getVerifyCodeKey(applier));
        }
    }
}
