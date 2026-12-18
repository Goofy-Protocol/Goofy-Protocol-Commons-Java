package com.masl.goofy_protocol_commons.exception.fids.server;

import com.masl.goofy_protocol_commons.exception.base.BaseServerException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(errorCode = AllFidsServerErrorCodes.SERVICE_BUCKET_FILE_ERROR)
public class ServiceBucketFileError extends BaseServerException {
    public ServiceBucketFileError() {
        super("An Error with the Service Bucket File occurred");
    }
}
