package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.LOGIN_ENTRY_ALREADY_EXISTS, detailFields = {"usernameHash"})
public class LoginEntryAlreadyExists extends BaseClientException {
    public LoginEntryAlreadyExists(String usernameHash) {
        super("Login Entry for \"" + usernameHash + "\" already exists", Map.of("usernameHash", usernameHash));
    }
}
