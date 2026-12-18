package com.masl.goofy_protocol_commons.exception.base;

import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 400)
public class BaseClientException extends BaseClassException {
    public BaseClientException(String message, Map<String, Object> errorDetails) {
        super(message, errorDetails);
    }

    public BaseClientException(String message) {
        super(message);
    }
}
