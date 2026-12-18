package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_TABLE_LOCK_INVALID, detailFields = {"tableUuid", "lockToken"})
public class ServiceTableLockInvalid extends BaseClientException {
    public ServiceTableLockInvalid(String tableUuid, String lockToken) {
        super("Lock Token for Service Table with UUID \"" + tableUuid + "\" invalid", Map.of("tableUuid", tableUuid, "lockToken", lockToken));
    }
}