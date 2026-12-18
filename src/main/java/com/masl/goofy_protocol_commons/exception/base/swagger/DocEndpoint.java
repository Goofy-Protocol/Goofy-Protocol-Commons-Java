package com.masl.goofy_protocol_commons.exception.base.swagger;

import io.swagger.v3.oas.annotations.Operation;

import java.lang.annotation.*;

// This should be added to all endpoints to allow proper swagger documentation
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Operation
public @interface DocEndpoint {
    String summary() default "";
    String description() default "";
}
