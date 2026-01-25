package io.gateway.common.exception;

import io.gateway.common.enums.ResponseCode;

import java.io.Serial;

/**
 * @version 1.0.0
 * @description 不匹配路径异常
 */
public class NoMatchPathException extends BaseException{
    @Serial
    private static final long serialVersionUID = -5629541182925855367L;

    public NoMatchPathException() {
        this(ResponseCode.PATH_NO_MATCHED);
    }

    public NoMatchPathException(ResponseCode code) {
        super(code.getMessage(), code);
    }

    public NoMatchPathException(Throwable cause, ResponseCode code) {
        super(code.getMessage(), cause, code);
    }
}
