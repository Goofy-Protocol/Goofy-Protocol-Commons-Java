package com.masl.goofy_protocol_commons.exception.common.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(httpStatus = 405, errorCode = AllSharedClientErrorCodes.REGISTRATION_NOT_ALLOWED)
public class RegistrationNotAllowed extends BaseClientException {
    public RegistrationNotAllowed() {
        super("Registrations are not allowed");
    }
}
