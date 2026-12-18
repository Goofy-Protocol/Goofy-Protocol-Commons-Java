package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.IDENTITY_ENTRY_QUOTA_EXCEEDED, detailFields={"quota"})
public class IdentityEntryQuotaExceeded extends BaseClientException {
    public IdentityEntryQuotaExceeded(int quota) {
        super("Identity Entry Quota of " + quota + " exceeded!", Map.of("quota", quota));
    }
}
