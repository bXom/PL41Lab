package com.bxom.pl41utils.annotation;

import com.bxom.pl41utils.enums.FuncEmitSource;
import com.bxom.pl41utils.enums.FuncPermType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static com.bxom.pl41utils.enums.FuncEmitSource.OPEN_API;
import static com.bxom.pl41utils.enums.FuncPermType.SYS_ADMIN;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface UserPermAnno {
    // 方法权限
    FuncPermType funcPermType() default SYS_ADMIN;

    // 调用来源
    FuncEmitSource emitSource() default OPEN_API;
}
