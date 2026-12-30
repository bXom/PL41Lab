package com.bxom.pl41utils.exception;

import com.bxom.pl41utils.exception.base.BaseException;
import lombok.Getter;

/**
 * 参数无效
 */
@Getter
public class ParametersException extends BaseException {
    private final String key;
    private final String val;
    private static final long serialVersionUID = 1L;

    public ParametersException(String key, String val) {
        super("invalid.paramters", "key: '" + key + "', val: '" + val + "'");
        this.key = key;
        this.val = val;
    }
}
