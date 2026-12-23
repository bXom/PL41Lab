package com.bxom.pl41utils.feign.mysql;

import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Component
@FeignClient(name = "pl41-mysql-service", contextId = "mysql-entity",
        path = "/entity", fallbackFactory = EntityFallbackFactory.class)
public interface EntityInter {
    @PostMapping("/signin")
    ResultInfo<?> entityRegisterUser(@RequestBody EntityRegisterUserDTO user);

    @PostMapping("/user/add")
    ResultInfo<?> addEntityByGuestUser(@RequestBody EntityInsertDTO entity);
}
