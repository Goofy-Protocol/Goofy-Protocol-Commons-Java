package com.masl.goofy_protocol_commons.exception.common.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllSharedClientErrorCodes.INVALID_REGISTER_CODE, detailFields = {"code"})
public class InvalidRegisterCode extends BaseClientException {
    public InvalidRegisterCode(String code) {
        super("Invalid register code: " + code, Map.of("code", code));
    }
}
