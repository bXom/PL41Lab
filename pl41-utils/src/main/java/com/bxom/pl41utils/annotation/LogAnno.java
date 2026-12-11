package com.bxom.pl41utils.annotation;

import com.bxom.pl41utils.enums.OperateType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogAnno {
    String title();

    OperateType operateType() default OperateType.OTHER;
}
