package com.bxom.pl41utils.exception.entity;

import com.bxom.pl41utils.exception.base.BaseException;

/**
 * 主体信息异常类
 */
public class EntityException extends BaseException {
    private static final long serialVersionUID = 1L;

    public EntityException(String code, Object[] args) {
        super("entity", code, args, null);
    }
}
