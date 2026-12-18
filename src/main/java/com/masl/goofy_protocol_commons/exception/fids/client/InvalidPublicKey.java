package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.INVALID_PUBLIC_KEY, description = "This means that a Public Key is invalid.")
public class InvalidPublicKey extends BaseClientException {
    public InvalidPublicKey() {
        super("Invalid public key");
    }
}
