package com.masl.goofy_protocol_commons.exception.base.swagger;

import com.masl.goofy_protocol_commons.exception.base.BaseClassException;
import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.method.HandlerMethod;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

// TODO: Make a derived class & give it the @Component
// This makes the Swagger automatically document all possibly thrown (checked) Exceptions and documents them
@Slf4j
public abstract class BaseOpenApiCustomizer implements OperationCustomizer {
    public BaseOpenApiCustomizer() {
        log.debug("Initializing Swagger Magic");
    }

    @Override
    public Operation customize(Operation operation, HandlerMethod handlerMethod) {
        // Get the Method and Check Annotations
        Method m = handlerMethod.getMethod();
        DocEndpoint DocEndpoint = AnnotatedElementUtils.findMergedAnnotation(m, DocEndpoint.class);
        if (DocEndpoint == null)
            return operation;

        log.debug(" > MATCH handler method: {}", handlerMethod);

        // Check for @PreAuthorize
        String authVal = "ANY";
        PreAuthorize preAuth = AnnotatedElementUtils.findMergedAnnotation(m, PreAuthorize.class);
        if (preAuth != null) {
            authVal = preAuth.value()
                    .replaceAll(Pattern.quote("hasRole('"), "")
                    .replaceAll(Pattern.quote("')"), "")
                    .replaceAll(Pattern.quote("ROLE_"), "");
            log.debug("  > Auth: {}", authVal);
        }

        // Set Summary, Description and Auth Tag
        operation.setSummary(DocEndpoint.summary());
        operation.setDescription("(Auth Roles: " + authVal + ")<br>" + DocEndpoint.description());
        operation.addTagsItem("[Auth: " + authVal + "]");

        // Get Responses
        ApiResponses responses = operation.getResponses();
        // log.debug(" > Existing Responses: {}", responses);

        // Check Exceptions
        log.debug(" > Exception Types: {}", Arrays.toString(m.getExceptionTypes()));
        for (Class<?> exType : m.getExceptionTypes()) {
            if (!BaseClassException.class.isAssignableFrom(exType))
                continue;
            log.debug("  > MATCH Exception Type: {}", exType);

            // Get the Error Detail Fields
            String[] detailFieldsArr = BaseClassException.detailFieldsFor(exType);
            Map<String, Object> detailFields = Arrays.stream(detailFieldsArr).collect(Collectors.toMap(f -> f, _ -> "..."));

            // Use The DocErrorDto as the Schema base, since it doesn't get used we have to explicitly force it
            Schema schema = ModelConverters.getInstance().read(DocErrorDto.class).get("DocErrorDto");
            schema.setExample(new DocErrorDto(
                    BaseClassException.errorCodeFor(exType),
                    "Error message for " + exType.getSimpleName(),
                    detailFields));

            // Create and Add the API Response
            String httpStatus = BaseClassException.httpStatusFor(exType) + " / " + BaseClassException.errorCodeFor(exType);
            String descStr = BaseClassException.descriptionFor(exType); descStr = descStr.isEmpty() ? "" : ":<br>" + descStr;
            ApiResponse response = new ApiResponse()
                    .description(exType.getSimpleName().replaceAll("([a-z0-9])([A-Z])", "$1 $2") + descStr)
                    .content(new Content().addMediaType(
                            "application/json",
                            new MediaType().schema(schema)
                    ));
            responses.addApiResponse(httpStatus, response);
        }

        return operation;
    }
}
