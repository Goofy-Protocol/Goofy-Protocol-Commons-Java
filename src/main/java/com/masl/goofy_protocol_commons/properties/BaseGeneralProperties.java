package com.masl.goofy_protocol_commons.properties;

import lombok.Data;

import java.net.URI;

// TODO: Make a derived class & give it the @ConfigurationProperties(prefix = "goofy.general")
@Data
public abstract class BaseGeneralProperties {
    protected String frontendUrl;
    protected String url;
    protected String name;
    protected String description;
    protected String contact;
    // public final static String version = "0.7.1";

    public String getDomain() {
        URI uri = URI.create(url);
        String host = uri.getHost();

        // Return with/without Port
        int port = uri.getPort();
        return (port == -1) ? host : host + ":" + port;
    }

    public String getDomainHost() {
        URI uri = URI.create(url);
        return uri.getHost();
    }
}
