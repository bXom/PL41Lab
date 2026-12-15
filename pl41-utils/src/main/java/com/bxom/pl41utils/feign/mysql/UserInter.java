package com.bxom.pl41utils.feign.mysql;

import com.bxom.pl41utils.models.dto.UserLoginDTO;
import com.bxom.pl41utils.models.dto.UserRegisterGuestUserDTO;
import com.bxom.pl41utils.models.resp.ResultInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Component
@FeignClient(name = "pl41-mysql-service", contextId = "mysql-user",
        url = "${pl41.mysql-service.url}", path = "/user", fallbackFactory = UserFallbackFactory.class)
public interface UserInter {
    @PostMapping("/signin/guest")
    ResultInfo<?> registerAsGuest(@RequestBody UserRegisterGuestUserDTO user);

    @PostMapping("/login/account")
    ResultInfo<?> loginByAccount(@RequestBody UserLoginDTO user);

    @PostMapping("/login/phone")
    ResultInfo<?> loginByPhone(@RequestBody UserLoginDTO user);
}
