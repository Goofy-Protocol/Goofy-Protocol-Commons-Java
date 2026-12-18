package com.masl.goofy_protocol_commons.exception.common.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

@DocHttpErrorCode(httpStatus = 413, errorCode = AllSharedClientErrorCodes.CONTENT_TOO_LARGE, description = "This means that the content/payload sent to the server is too large.")
public class ContentTooLarge extends BaseClientException {
    public ContentTooLarge() {
        super("Content/Payload too large");
    }
}
