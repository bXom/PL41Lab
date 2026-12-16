package com.bxom.pl41utils.exception.entity;

import lombok.Getter;

/**
 * 主体名称已注册
 */
@Getter
public class EntityNameExistException extends EntityException {
    private final String name;
    private static final long serialVersionUID = 1L;

    public EntityNameExistException(String name) {
        super("entity.name.exist", null);
        this.name = name;
    }
}
