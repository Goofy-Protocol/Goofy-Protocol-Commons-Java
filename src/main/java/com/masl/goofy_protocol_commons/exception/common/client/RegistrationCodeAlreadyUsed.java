package com.masl.goofy_protocol_commons.exception.common.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllSharedClientErrorCodes.REGISTRATION_CODE_ALREADY_USED, detailFields = {"code"})
public class RegistrationCodeAlreadyUsed extends BaseClientException {
    public RegistrationCodeAlreadyUsed(String code) {
        super("Code already used: " + code, Map.of("code", code));
    }
}
