package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_ENTRY_INVALID)
public class ServiceEntryInvalid extends BaseClientException {
    public ServiceEntryInvalid() {
        super("Service Entry is not Valid");
    }
}
