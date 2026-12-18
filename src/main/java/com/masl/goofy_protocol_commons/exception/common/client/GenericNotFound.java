package com.masl.goofy_protocol_commons.exception.common.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(httpStatus = 404, errorCode = AllSharedClientErrorCodes.GENERIC_NOT_FOUND, detailFields = {"id"}, description = "The provided ID does not exist.")
public class GenericNotFound extends BaseClientException {
    public GenericNotFound(Long id) {
        super("ID not found: " + id, Map.of("id", id));
    }
}
