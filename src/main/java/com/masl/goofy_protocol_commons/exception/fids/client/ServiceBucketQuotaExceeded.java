package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_BUCKET_QUOTA_EXCEEDED, detailFields = {"quotaName"}, description = "Service Bucket Entry had Quota exceeded! QuotaNames: `maxItemSize`, `maxBucketSize`, `maxItemCount`")
public class ServiceBucketQuotaExceeded extends BaseClientException {
    public ServiceBucketQuotaExceeded(String quotaName) {
        super("Service Bucket Entry had Quota \"" + quotaName + "\" exceeded!", Map.of("quotaName", quotaName));
    }
}