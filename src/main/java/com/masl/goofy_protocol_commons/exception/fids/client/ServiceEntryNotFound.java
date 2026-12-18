package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllFidsClientErrorCodes.SERVICE_ENTRY_NOT_FOUND, detailFields = {"uuid"})
public class ServiceEntryNotFound extends BaseClientException {
    public ServiceEntryNotFound(String uuid) {
        super("Service Entry for \"" + uuid + "\" not found", Map.of("uuid", uuid));
    }
}
