package com.masl.goofy_protocol_commons.dto.fids.response;

import com.masl.goofy_protocol_commons.exception.common.server.FidsRequestError;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FidsErrorDto {
    @NotNull
    public Integer errorCode;
    @NotNull
    public String message;
    public Map<String, Object> errorDetails;

    public void throwFidsErr() throws FidsRequestError {
        throw new FidsRequestError(this.toString());
    }
}
