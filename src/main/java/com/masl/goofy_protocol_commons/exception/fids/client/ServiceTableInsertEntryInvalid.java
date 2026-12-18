package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_TABLE_INSERT_ENTRY_INVALID, detailFields = {"reason"})
public class ServiceTableInsertEntryInvalid extends BaseClientException {
    public ServiceTableInsertEntryInvalid(String reason) {
        super("Service Table Insert Entry is invalid: " + reason, Map.of("reason", reason));
    }
}