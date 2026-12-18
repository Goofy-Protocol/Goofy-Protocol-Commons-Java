package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.LOGIN_ENTRY_INVALID)
public class LoginEntryInvalid extends BaseClientException {
    public LoginEntryInvalid() {
        super("Login Entry is not Valid");
    }
}
