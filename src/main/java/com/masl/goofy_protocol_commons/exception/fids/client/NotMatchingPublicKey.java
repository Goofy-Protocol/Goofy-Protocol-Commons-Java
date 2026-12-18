package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.INVALID_PUBLIC_KEY_HANDLE_MAPPING, detailFields={"handle", "pubSplitKey"}, description = "This means that a Public Key does not correctly map to the provided handle.")
public class NotMatchingPublicKey extends BaseClientException {
    public NotMatchingPublicKey(String handle, String pubSplitKey) {
        super("Invalid public key mapping for: " + handle, Map.of("handle", handle, "pubSplitKey", pubSplitKey));
    }
}
