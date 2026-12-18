package com.masl.goofy_protocol_commons.dto.fids.both;

import com.masl.goofy_protocol_commons.exception.fids.client.InvalidPublicKey;
import com.masl.goofy_protocol_commons.exception.fids.client.InvalidSignedObject;
import com.masl.goofy_protocol_commons.exception.fids.client.NotMatchingPublicKey;
import com.masl.goofy_protocol_core.crypto.connected.HandleCrypto;
import com.masl.goofy_protocol_core.crypto.isolated.asymm.GlobAsymmCrypto;
import com.masl.goofy_protocol_commons.config.CommonFieldSize;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IdentityStorageEntryDto {
    @NotBlank
    @Size(max = CommonFieldSize.HANDLE_LEN)
    private String handle;

    @NotNull
    @Size(max = CommonFieldSize.TITLE_LEN)
    private String name;

    @NotBlank
    @Size(max = CommonFieldSize.PUB_KEY_LEN)
    private String pubSplitKey;

    @NotBlank
    @Size(max = CommonFieldSize.FULL_KEY_LEN)
    private String encKeypairEntry;

    @NotBlank
    @Size(max = CommonFieldSize.SIGNATURE_LEN)
    private String encKeypairEntrySignature;

    private IdentityPublicDataDto publicJsonData;

    public static void checkValidity(IdentityStorageEntryDto entry, HandleCrypto handleCrypto, GlobAsymmCrypto asymmCrypto) throws InvalidSignedObject, InvalidPublicKey, NotMatchingPublicKey {
        if (!asymmCrypto.checkPublicSplitKey(entry.getPubSplitKey()))
            throw new InvalidPublicKey();
        if (!handleCrypto.verifyKeyAndHandle(entry.getPubSplitKey(), entry.getHandle()))
            throw new NotMatchingPublicKey(entry.getHandle(), entry.getPubSplitKey());
        if (!asymmCrypto.verifyStr(entry.getEncKeypairEntry(), entry.getEncKeypairEntrySignature(), entry.getPubSplitKey()))
            throw new InvalidSignedObject();
    }
}
