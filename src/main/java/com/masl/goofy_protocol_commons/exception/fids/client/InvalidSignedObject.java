package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.INVALID_SIGNED_OBJECT, description = "This means that a Signature for an Object is invalid.")
public class InvalidSignedObject extends BaseClientException {
    public InvalidSignedObject() {
        super("Invalid signature for object");
    }
}
