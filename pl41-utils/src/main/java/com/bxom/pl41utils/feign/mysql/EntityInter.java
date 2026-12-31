package com.bxom.pl41utils.feign.mysql;

import com.bxom.pl41utils.models.dto.EntityInsertDTO;
import com.bxom.pl41utils.models.dto.EntityLoginDTO;
import com.bxom.pl41utils.models.dto.EntityRegisterUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import static com.bxom.pl41utils.constant.Constants.REQ_HEAD_USER_INFO;

@Component
@FeignClient(name = "pl41-mysql-service", contextId = "mysql-entity",
        path = "/entity", fallbackFactory = EntityFallbackFactory.class)
public interface EntityInter {
    @PostMapping("/signin")
    ResultInfo<?> entityRegisterUser(@RequestBody EntityRegisterUserDTO user);

    @PostMapping("/user/add")
    ResultInfo<?> addEntityByGuestUser(@RequestBody EntityInsertDTO entity,
                                       @RequestHeader(REQ_HEAD_USER_INFO) String user);

    @PostMapping("/login")
    ResultInfo<?> login(@RequestBody EntityLoginDTO entity);

    @PostMapping("/g/applier")
    ResultInfo<?> searchEntityByApplier(@RequestBody EntityLoginDTO entity);
}
