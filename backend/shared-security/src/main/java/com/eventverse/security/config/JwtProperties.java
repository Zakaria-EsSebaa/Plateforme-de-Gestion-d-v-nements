package com.eventverse.security.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security.jwt")
public class JwtProperties {

    /**
     * Shared signing secret across microservices.
     * Default value is long enough for HS256 HMAC.
     */
    private String secret = "ChangeMeToAStrongSecretKeyForJwtSigning123!";

    /**
     * Expiration expressed in milliseconds.
     */
    private long expirationMs = 24 * 60 * 60 * 1000L;

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public long getExpirationMs() {
        return expirationMs;
    }

    public void setExpirationMs(long expirationMs) {
        this.expirationMs = expirationMs;
    }
}

