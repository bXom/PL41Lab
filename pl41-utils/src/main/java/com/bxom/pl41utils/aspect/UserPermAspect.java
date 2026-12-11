package com.bxom.pl41utils.aspect;

import com.bxom.pl41utils.annotation.UserPermAnno;
import com.bxom.pl41utils.enums.FuncPermType;
import com.bxom.pl41utils.models.User;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import static com.bxom.pl41utils.enums.FuncEmitSource.FEIGN_API;

@Aspect
@Component
public class UserPermAspect {
    @Around(value = "@annotation(userPermAnno) && args(user)", argNames = "point,userPermAnno,user")
    public Object around(ProceedingJoinPoint point, UserPermAnno userPermAnno, User user) throws Throwable {
        // 内部调用 / 访客权限 ，直接放行
        if (FEIGN_API.equals(userPermAnno.emitSource()) || FuncPermType.GUEST_USER.equals(userPermAnno.funcPermType())) {
            return point.proceed();
        } else {
            // TODO: check auth
            return point.proceed();
        }
    }
}
