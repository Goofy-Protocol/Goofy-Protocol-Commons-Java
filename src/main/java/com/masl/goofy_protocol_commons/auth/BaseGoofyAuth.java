package com.masl.goofy_protocol_commons.auth;

import com.masl.goofy_protocol_core.crypto.connected.request.SignedRequest;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

// TODO: Make a derived class
public abstract class BaseGoofyAuth implements Authentication {
    protected final List<GrantedAuthority> authorities;
    protected final SignedRequest signedRequest;
    protected boolean isAuthenticated;
//    private final boolean isIdentity;
//    private final boolean isAdmin;
//    private final boolean isUser;
//    private final boolean isRestricted;

    public BaseGoofyAuth() {
        signedRequest = null;
        authorities = new ArrayList<>();
        isAuthenticated = false;
    }

    // Make sure to use new SimpleGrantedAuthority("ROLE_" + ROLES.XYZ)
    public BaseGoofyAuth(SignedRequest signedRequest, List<GrantedAuthority> authorities) {
        if (signedRequest == null)
            throw new IllegalArgumentException("SignedRequest cannot be null for authenticated BaseGoofyAuth");

        this.signedRequest = signedRequest;
        this.authorities = authorities;
    }

//    public BaseGoofyAuth(SignedRequest signedRequest, boolean isIdentity, boolean isUser, boolean isAdmin, boolean isRestricted) {
//        if (signedRequest == null)
//            throw new IllegalArgumentException("SignedRequest cannot be null for authenticated GoofyAuth");
//
//        this.signedRequest = signedRequest;
//        isAuthenticated = true;
//        authorities = new ArrayList<>();
//
//        authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.OUTSIDE_ENTITY));
//        if (isIdentity)
//            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.REGISTERED_IDENTITY));
//        if (isUser)
//            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.REGISTERED_USER));
//        if (isAdmin)
//            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.ADMIN));
//        if (isRestricted)
//            authorities.add(new SimpleGrantedAuthority("ROLE_" + ROLES.RESTRICTED));
//    }

    public abstract BaseGoofyAuthUser createAuthUser();
    // return new BaseGoofyAuthUser(signedRequest.handle(), isIdentity, isUser, isAdmin, isRestricted, signedRequest);

    @Override
    public @NonNull Collection<? extends GrantedAuthority> getAuthorities() {
        return new ArrayList<>(authorities);
    }

    @Override
    public @Nullable Object getCredentials() {
        return null;
    }

    @Override
    public @Nullable Object getDetails() {
        return null;
    }

    @Override
    public @Nullable Object getPrincipal() {
        if (signedRequest == null)
            return null;

        return createAuthUser();
    }

    @Override
    public boolean isAuthenticated() {
        return isAuthenticated;
    }

    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
        this.isAuthenticated = isAuthenticated;
    }

    @Override
    public String getName() {
        if (signedRequest == null)
            return "GUEST";
        return signedRequest.handle();
    }
}
