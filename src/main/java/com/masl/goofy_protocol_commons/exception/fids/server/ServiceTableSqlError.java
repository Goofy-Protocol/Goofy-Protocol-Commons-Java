package com.masl.goofy_protocol_commons.exception.fids.server;

import com.masl.goofy_protocol_commons.exception.base.BaseServerException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsServerErrorCodes.SERVICE_TABLE_SQL_ERROR, detailFields = {"tableUuid", "errorMessage"})
public class ServiceTableSqlError extends BaseServerException {
    public ServiceTableSqlError(String tableUuid, String errorMessage) {
        super("Service Table with UUID \"" + tableUuid + "\" encountered an SQL Error: " + errorMessage, Map.of("tableUuid", tableUuid, "errorMessage", errorMessage));
    }
}