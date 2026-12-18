package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.IDENTITY_ENTRY_ALREADY_EXISTS, detailFields = {"handle"})
public class IdentityEntryAlreadyExists extends BaseClientException {
    public IdentityEntryAlreadyExists(String handle) {
        super("Identity Entry for \"" + handle + "\" already exists", Map.of("handle", handle));
    }
}
