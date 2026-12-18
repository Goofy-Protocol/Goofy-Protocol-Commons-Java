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
public class GeneralReportDto {
    @NotBlank
    @Size(max = CommonFieldSize.TITLE_LEN)
    private String title;

    @NotBlank
    @Size(max = CommonFieldSize.NORMAL_TEXT_LEN)
    private String description;

    @NotBlank
    @Size(max = CommonFieldSize.SHORT_TEXT_LEN)
    private String contact;
}
