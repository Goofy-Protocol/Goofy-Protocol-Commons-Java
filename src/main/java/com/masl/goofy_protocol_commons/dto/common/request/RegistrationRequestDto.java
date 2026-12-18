package com.masl.goofy_protocol_commons.dto.common.request;

import com.masl.goofy_protocol_commons.config.CommonFieldSize;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationRequestDto {
    @NotBlank
    @Size(max = CommonFieldSize.NORMAL_TEXT_LEN)
    private String message;

    @NotBlank
    @Size(max = CommonFieldSize.SHORT_TEXT_LEN)
    private String contact;

    private String optEmail;
}
