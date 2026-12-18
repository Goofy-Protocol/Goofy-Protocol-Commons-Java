package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_ENTRY_QUOTA_EXCEEDED, detailFields={"quota"})
public class ServiceEntryQuotaExceeded extends BaseClientException {
    public ServiceEntryQuotaExceeded(int quota) {
        super("Service Entry Quota of " + quota + " exceeded!", Map.of("quota", quota));
    }
}
