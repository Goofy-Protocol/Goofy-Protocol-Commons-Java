package com.masl.goofy_protocol_commons.exception.common.server;

import com.masl.goofy_protocol_commons.exception.base.BaseServerException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllSharedServerErrorCodes.FIDS_REQUEST_VALIDATION_ERROR, detailFields = {"errorStr"})
public class FidsRequestValidationError extends BaseServerException {
    public FidsRequestValidationError(String errorStr) {
        super("Sending Request to FIDS returned error: " + errorStr, Map.of("errorStr", errorStr));
    }
}
