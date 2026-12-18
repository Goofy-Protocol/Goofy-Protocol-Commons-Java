package com.masl.goofy_protocol_commons.auth;

import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.security.Principal;

// TODO: Make a derived class
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public abstract class BaseGoofyAuthUser implements Principal {
    protected String handle;

//    private Boolean identity;
//
//    private Boolean user;
//
//    private Boolean admin;
//
//    private Boolean restricted;

    protected SignedRequest signedRequest;

    @Override
    public String getName() {
        return handle;
    }
}
