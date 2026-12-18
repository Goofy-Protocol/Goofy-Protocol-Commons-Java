package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_TABLE_QUERY_INVALID, detailFields = {"reason"})
public class ServiceTableQueryInvalid extends BaseClientException {
    public ServiceTableQueryInvalid(String reason) {
        super("Service Table Query is invalid: " + reason, Map.of("reason", reason));
    }
}