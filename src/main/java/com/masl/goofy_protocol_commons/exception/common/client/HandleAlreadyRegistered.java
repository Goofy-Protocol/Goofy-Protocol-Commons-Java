package com.masl.goofy_protocol_commons.exception.common.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllSharedClientErrorCodes.HANDLE_ALREADY_REGISTERED, detailFields = {"handle"})
public class HandleAlreadyRegistered extends BaseClientException {
    public HandleAlreadyRegistered(String handle) {
        super("Handle already registered: " + handle, Map.of("handle", handle));
    }
}
