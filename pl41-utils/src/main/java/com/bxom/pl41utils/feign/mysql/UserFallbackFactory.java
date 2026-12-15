package com.bxom.pl41utils.feign.mysql;

import com.bxom.pl41utils.models.User;
import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.resp.ResultCode;
import com.bxom.pl41utils.models.resp.ResultInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserFallbackFactory implements FallbackFactory<UserInter> {
    /**
     * Returns an instance of the fallback appropriate for the given cause.
     *
     * @param cause cause of an exception.
     * @return fallback
     */
    @Override
    public UserInter create(Throwable cause) {
        log.error("调用 mysql 用户服务失败，进入登录降级处理", cause);
        return new UserInter() {
            @Override
            public ResultInfo<?> registerAsGuest(UserRegisterGuestUserDTO user) {
                return new ResultInfo<>(ResultCode.SYSTEM_ERROR);
            }

            @Override
            public ResultInfo<User> loginByAccount(UserLoginDTO user) {
                return new ResultInfo<>(ResultCode.SYSTEM_ERROR);
            }

            @Override
            public ResultInfo<User> loginByPhone(UserLoginDTO user) {
                return new ResultInfo<>(ResultCode.SYSTEM_ERROR);
            }
        };
    }
}
