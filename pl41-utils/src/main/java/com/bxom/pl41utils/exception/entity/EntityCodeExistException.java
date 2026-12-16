package com.bxom.pl41utils.exception.entity;

import lombok.Getter;

/**
 * 主体编码已注册
 */
@Getter
public class EntityCodeExistException extends EntityException {
    private final String code;
    private static final long serialVersionUID = 1L;

    public EntityCodeExistException(String code) {
        super("entity.code.exist", null);
        this.code = code;
    }
}
