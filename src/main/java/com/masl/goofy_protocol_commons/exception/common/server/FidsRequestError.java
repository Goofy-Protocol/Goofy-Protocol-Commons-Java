package com.masl.goofy_protocol_commons.exception.common.server;

import com.masl.goofy_protocol_commons.exception.base.BaseServerException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllSharedServerErrorCodes.FIDS_REQUEST_ERROR, detailFields = {"errorStr"})
public class FidsRequestError extends BaseServerException {
    public FidsRequestError(String errorStr) {
        super("Sending Request to FIDS returned error: " + errorStr, Map.of("errorStr", errorStr));
    }
}
