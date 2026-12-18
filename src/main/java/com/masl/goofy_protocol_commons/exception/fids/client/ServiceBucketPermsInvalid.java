package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.SERVICE_BUCKET_PERMS_INVALID)
public class ServiceBucketPermsInvalid extends BaseClientException {
    public ServiceBucketPermsInvalid() {
        super("Service Bucket Permissions are invalid");
    }
}
