package com.masl.goofy_protocol_commons.exception.common.server;

import com.masl.goofy_protocol_commons.exception.base.BaseServerException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllSharedServerErrorCodes.PUBLIC_KEY_LOOKUP_FAILED, detailFields = {"handle"})
public class PublicKeyLookupFailed extends BaseServerException {
    public PublicKeyLookupFailed(String handle) {
        super("Public key lookup failed for handle: " + handle, Map.of("handle", handle));
    }
}
