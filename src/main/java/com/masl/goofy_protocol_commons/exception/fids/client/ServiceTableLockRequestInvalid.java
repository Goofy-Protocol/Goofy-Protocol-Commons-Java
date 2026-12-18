package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_TABLE_LOCK_REQUEST_INVALID, detailFields = {"tableUuid"})
public class ServiceTableLockRequestInvalid extends BaseClientException {
    public ServiceTableLockRequestInvalid(String tableUuid) {
        super("Lock Request for Service Table with UUID \"" + tableUuid + "\" invalid", Map.of("tableUuid", tableUuid));
    }
}