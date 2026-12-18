package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllFidsClientErrorCodes.SERVICE_BUCKET_NOT_FOUND, detailFields = {"fileUuid"})
public class ServiceBucketNotFound extends BaseClientException {
    public ServiceBucketNotFound(String fileUuid) {
        super("Service Bucket with File UUID \"" + fileUuid + "\" not found", Map.of("fileUuid", fileUuid));
    }
}