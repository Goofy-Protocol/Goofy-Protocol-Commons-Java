package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllFidsClientErrorCodes.LOGIN_ENTRY_NOT_FOUND, detailFields = {"usernameHash"})
public class LoginEntryNotFound extends BaseClientException {
    public LoginEntryNotFound(String usernameHash) {
        super("Login Entry for \"" + usernameHash + "\" not found", Map.of("usernameHash", usernameHash));
    }
}
