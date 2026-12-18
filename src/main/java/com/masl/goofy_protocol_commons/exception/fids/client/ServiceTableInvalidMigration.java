package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_TABLE_INVALID_MIGRATION, detailFields = {"tableUuid", "reason"})
public class ServiceTableInvalidMigration extends BaseClientException {
    public ServiceTableInvalidMigration(String tableUuid, String reason) {
        super("Service Table with UUID \"" + tableUuid + "\" has invalid migration: " + reason, Map.of("tableUuid", tableUuid, "reason", reason));
    }
}