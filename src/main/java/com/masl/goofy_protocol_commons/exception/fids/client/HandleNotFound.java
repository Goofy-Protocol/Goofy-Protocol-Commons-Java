package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllFidsClientErrorCodes.HANDLE_NOT_FOUND, detailFields = {"handle"})
public class HandleNotFound extends BaseClientException {
    public HandleNotFound(String handle) {
        super("User with Handle \"" + handle + "\" not found", Map.of("handle", handle));
    }
}
