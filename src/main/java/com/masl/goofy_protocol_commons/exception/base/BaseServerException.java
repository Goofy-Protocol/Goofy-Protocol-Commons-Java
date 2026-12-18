package com.masl.goofy_protocol_commons.exception.base;

import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 500)
public class BaseServerException extends BaseClassException {
    public BaseServerException(String message, Map<String, Object> errorDetails) {
        super(message, errorDetails);
    }

    public BaseServerException(String message) {
        super(message);
    }
}
