package com.masl.goofy_protocol_commons.dto.common.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterStatusDto {
    private Boolean registrationsAllowed;
    private String checkMethod;
}
