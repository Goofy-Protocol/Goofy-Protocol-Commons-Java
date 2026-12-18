package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_TABLE_QUOTA_EXCEEDED, detailFields = {"quotaName"}, description = "Service Table Entry had Quota exceeded! QuotaNames: `tableMaxDbSize`, `tableMaxFieldSize`, `tableMaxTables`, `tableMaxCols`, `tableMaxRows`, `tableMaxPermissionCount`, `generalMaxNameSize`, `tableQueryMaxResultCount`, `tableQueryMaxConditionCount`, `tableQueryMaxQueryLength`")
public class ServiceTableQuotaExceeded extends BaseClientException {
    public ServiceTableQuotaExceeded(String quotaName) {
        super("Service Table Entry had Quota \"" + quotaName + "\" exceeded!", Map.of("quotaName", quotaName));
    }
}