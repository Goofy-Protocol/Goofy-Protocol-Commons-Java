package com.masl.goofy_protocol_commons.properties;

import lombok.Data;

import java.util.List;
import java.util.regex.Pattern;

// TODO: Make a derived class & give it the @ConfigurationProperties(prefix = "goofy.register")
@Data
public abstract class BaseRegisterProperties {
    protected Boolean registrationsAllowed;
    protected String checkMethod;
    protected String autoAllowDomains; // If a handle is from this domain, it does not need a register code

    public List<String> getAllowedDomains() {
        if (autoAllowDomains == null || autoAllowDomains.isEmpty()) {
            return List.of();
        }
        return List.of(autoAllowDomains.split(Pattern.quote(",")));
    }
}
