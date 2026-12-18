package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllFidsClientErrorCodes.SERVICE_TABLE_NOT_FOUND, detailFields = {"tableUuid"})
public class ServiceTableNotFound extends BaseClientException {
    public ServiceTableNotFound(String tableUuid) {
        super("Service Table with UUID \"" + tableUuid + "\" not found", Map.of("tableUuid", tableUuid));
    }
}