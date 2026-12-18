package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllFidsClientErrorCodes.IDENTITY_ENTRY_NOT_FOUND, detailFields = {"handle"})
public class IdentityEntryNotFound extends BaseClientException {
    public IdentityEntryNotFound(String handle) {
        super("Identity Entry for \"" + handle + "\" not found", Map.of("handle", handle));
    }
}
