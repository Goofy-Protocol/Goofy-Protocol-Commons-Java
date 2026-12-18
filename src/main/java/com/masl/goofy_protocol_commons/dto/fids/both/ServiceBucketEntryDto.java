package com.masl.goofy_protocol_commons.dto.fids.both;

import com.masl.goofy_protocol_commons.config.CommonFieldSize;
import com.masl.goofy_protocol_commons.config.DefaultCacheDuration;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceBucketEntryDto {
    @NotBlank
    @Size(max = CommonFieldSize.GENERIC_CODE_LEN)
    private String fileUuid;

    @NotBlank
    @Size(max = CommonFieldSize.SHORT_TEXT_LEN)
    private String contentType;

    @NotBlank
    @Size(max = CommonFieldSize.SHORT_TEXT_LEN)
    private String filename;

    @NotNull
    private DefaultCacheDuration cacheDuration;

    private Long contentSize;

    private Instant createdAt;

    @NotNull
    private String[] handlesWithReadPerms;

    @NotNull
    private String[] handlesWithWritePerms;
}
