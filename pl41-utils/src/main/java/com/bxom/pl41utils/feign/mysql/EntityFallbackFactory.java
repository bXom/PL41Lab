package com.bxom.pl41utils.feign.mysql;

import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultCode;
import com.bxom.pl41utils.models.resp.ResultInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EntityFallbackFactory implements FallbackFactory<EntityInter> {
    /**
     * Returns an instance of the fallback appropriate for the given cause.
     *
     * @param cause cause of an exception.
     * @return fallback
     */
    @Override
    public EntityInter create(Throwable cause) {
        log.error("调用 mysql 用户服务失败，进入登录降级处理", cause);
        return new EntityInter() {
            @Override
            public ResultInfo<?> entityRegisterUser(EntityRegisterUserDTO user) {
                return new ResultInfo<>(ResultCode.SYSTEM_ERROR);
            }

            @Override
            public ResultInfo<?> addEntityByGuestUser(EntityInsertDTO entity, String user) {
                return new ResultInfo<>(ResultCode.SYSTEM_ERROR);
            }

            @Override
            public ResultInfo<?> login(EntityLoginDTO entity) {
                return new ResultInfo<>(ResultCode.SYSTEM_ERROR);
            }

            @Override
            public ResultInfo<?> searchEntityByApplier(EntityLoginDTO entity) {
                return new ResultInfo<>(ResultCode.SYSTEM_ERROR);
            }
        };
    }
}
