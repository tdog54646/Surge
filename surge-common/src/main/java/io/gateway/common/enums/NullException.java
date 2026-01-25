package io.gateway.common.enums;


import io.gateway.common.exception.BaseException;

import java.io.Serial;

/**
 * @version 1.0.0
 * @description 空异常
 */
public class NullException extends BaseException {
    @Serial
    private static final long serialVersionUID = -47116666650886357L;

    public NullException(ResponseCode code) {
        super(code.getMessage(), code);
    }

    public NullException(Throwable cause, ResponseCode code) {
        super(code.getMessage(), cause, code);
    }
}
