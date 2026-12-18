package com.masl.goofy_protocol_commons.dto.fids.response;

import com.masl.goofy_protocol_commons.config.FidsRoles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MyUserInfoDto {
    private String handle;
    private String handleDomain;
    private String pubKey;
    private FidsRoles.AuthRoleEnumDto authRole;
    private boolean isRestricted;
}
