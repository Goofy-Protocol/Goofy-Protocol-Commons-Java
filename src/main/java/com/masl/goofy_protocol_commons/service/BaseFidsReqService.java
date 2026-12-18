package com.masl.goofy_protocol_commons.service;

import com.masl.goofy_protocol_commons.crypto.SimpleBaseHandleHelper;
import com.masl.goofy_protocol_commons.dto.fids.response.FidsErrorDto;
import com.masl.goofy_protocol_commons.exception.common.server.FidsRequestError;
import com.masl.goofy_protocol_commons.exception.common.server.FidsRequestValidationError;
import com.masl.goofy_protocol_commons.exception.fids.server.AllFidsServerErrorCodes;
import com.masl.goofy_protocol_core.crypto.connected.HandleCrypto;
import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import com.masl.goofy_protocol_core.crypto.isolated.asymm.AsymmCrypto;
import jakarta.validation.Validator;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

// TODO: Make a derived class & give it the @Service
public abstract class BaseFidsReqService {
    protected final RestClient restClient = RestClient.create();
    protected final ObjectMapper mapper = new ObjectMapper();

    protected final AsymmCrypto.AsymmFullKeyPair serverKeypair;
    protected final HandleCrypto handleCrypto;
    protected final Validator validator;

    public BaseFidsReqService(AsymmCrypto.AsymmFullKeyPair serverKeypair, HandleCrypto handleCrypto, Validator validator) {
        this.serverKeypair = serverKeypair;
        this.handleCrypto = handleCrypto;
        this.validator = validator;
    }

    public byte[] performFidsRequest(HttpMethod method, String fidsDomain, String path, byte[] body, Map<String, String> headers) {
        if (headers == null)
            headers = Map.of();

        MultiValueMap<String, String> multiHeaders = new LinkedMultiValueMap<>();
        headers.forEach(multiHeaders::add);

        for (var protocol : SimpleBaseHandleHelper.supportedFidsProtocols) {
            try {
                // TODO: Disable local IP Addresses / Domains / localhost if not in dev mode
                return restClient
                        .method(method)
                        .uri(protocol + fidsDomain + path)
                        .headers(allHeaders -> allHeaders.putAll(multiHeaders))
                        .contentType(isJSON(body) ? MediaType.APPLICATION_JSON : MediaType.TEXT_PLAIN)
                        .body(body)
                        .retrieve()
                        .body(byte[].class);
            } catch (RestClientResponseException e) {
                byte[] res = e.getResponseBodyAsByteArray();
                try {
                    FidsErrorDto errDto = mapper.readValue(res, FidsErrorDto.class);
                    if (validator.validate(errDto).isEmpty())
                        return res;
                } catch (Exception _) {}
            } catch (Exception _) {}
        }
        return null;
    }

    public <T, K> T performSignedRequest(Class<T> returnType, HttpMethod method, String fidsDomain, String path, K body, Map<String, String> extraHeaders) throws FidsRequestError, FidsRequestValidationError {
        return performSignedRequest(returnType, method, fidsDomain, path, mapper.writeValueAsBytes(body), extraHeaders);
    }

    public <T, K> T performSignedRequest(Class<T> returnType, HttpMethod method, String fidsDomain, String path, K body) throws FidsRequestError, FidsRequestValidationError {
        return performSignedRequest(returnType, method, fidsDomain, path, mapper.writeValueAsBytes(body), Map.of());
    }

    public <T> T performSignedRequest(Class<T> returnType, HttpMethod method, String fidsDomain, String path, byte[] body, Map<String, String> extraHeaders) throws FidsRequestError, FidsRequestValidationError {
        if (extraHeaders == null)
            extraHeaders = Map.of();

        try {
            // Create Signed Request
            SignedRequest req = SignedRequest.fromParts(serverKeypair, method.name(), path, body, handleCrypto);

            // Get Headers as MultiValueMap
            Map<String, String> headers = req.toHeadersWithPubKey();
            MultiValueMap<String, String> multiHeaders = new LinkedMultiValueMap<>();
            headers.forEach(multiHeaders::add);
            extraHeaders.forEach(multiHeaders::add);

            // Perform Request
            byte[] responseBytes = performFidsRequest(method, fidsDomain, path, body, multiHeaders.toSingleValueMap());
            if (responseBytes == null && returnType != void.class)
                throw new FidsRequestError("Failed to perform request to FIDS: " + method.name() + " " + fidsDomain + path);

            // Attempt to parse error
            try {
                FidsErrorDto errDto = mapper.readValue(responseBytes, FidsErrorDto.class);
                if (validator.validate(errDto).isEmpty()) {
                    if (errDto.errorCode == AllFidsServerErrorCodes.SERVICE_TABLE_LOCKED) {
                        shortSleep();
                        return performSignedRequest(returnType, method, fidsDomain, path, body, extraHeaders);
                    } else
                        errDto.throwFidsErr();
                }
            } catch (FidsRequestError e) {
                throw e;
            } catch (Exception _) {}

            // Check if return type is something like String, or byte[] and return it directly
            if (returnType == byte[].class)
                return returnType.cast(responseBytes);
            if (returnType == String.class)
                return returnType.cast(new String(responseBytes, java.nio.charset.StandardCharsets.UTF_8));
            if (returnType == void.class)
                return null;

            // Parse Result
            T result = mapper.readValue(responseBytes, returnType);

            // Validate
            var violations = validator.validate(result);
            if (!violations.isEmpty())
                throw new FidsRequestValidationError(violations.toString());

            // Return
            return result;
        } catch (FidsRequestError e) {
          throw e;
        } catch (Exception e) {
            throw new FidsRequestValidationError(e.getMessage());
        }
    }

    private boolean isJSON(byte[] data) {
        if (data == null)
            return false;

        try {
            mapper.readTree(data);
            return true;
        } catch (JacksonException _) {
            return false;
        }
    }

    private void shortSleep() {
        try {
            Thread.sleep((int)(Math.random() * 500) + 200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
