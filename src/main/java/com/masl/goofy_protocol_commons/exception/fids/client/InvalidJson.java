package com.masl.goofy_protocol_commons.exception.fids.client;

import com.masl.goofy_protocol_commons.exception.base.BaseClientException;
import com.masl.goofy_protocol_commons.exception.base.swagger.DocHttpErrorCode;

import java.util.Map;

@DocHttpErrorCode(errorCode = AllFidsClientErrorCodes.INVALID_JSON, detailFields = {"json"}, description = "The provided JSON is invalid and cannot be parsed.")
public class InvalidJson extends BaseClientException {
    public InvalidJson(String json) {
        super("Invalid JSON: " + json, Map.of("json", json));
    }
}
