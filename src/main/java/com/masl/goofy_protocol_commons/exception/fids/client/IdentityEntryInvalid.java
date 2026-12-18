package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.IDENTITY_ENTRY_INVALID)
public class IdentityEntryInvalid extends BaseClientException {
    public IdentityEntryInvalid() {
        super("Identity Entry is not Valid");
    }
}
