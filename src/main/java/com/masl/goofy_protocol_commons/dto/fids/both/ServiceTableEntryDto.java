package com.masl.goofy_protocol_commons.dto.fids.both;

import com.masl.goofy_protocol_commons.config.CommonFieldSize;
import com.masl.goofy_protocol_commons.dto.fids_query.both.TableColumnDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceTableEntryDto {
    private String tableUuid;

    @NotBlank
    @Size(max = CommonFieldSize.SHORT_TEXT_LEN)
    @Pattern(regexp = "^[a-z0-9_]+$", message = "Use only a-z, 0-9, and underscore (_)")
    private String tableName;

    // Schema
    private Integer schemaVersion;
    private TableColumnDto[] columns;

    private Instant createdAt;

    @NotNull
    private String[] handlesWithReadPerms;

    @NotNull
    private String[] handlesWithWritePerms;
}
