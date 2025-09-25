package com.url.url.shortner.sb.security.jwt;

import lombok.AllArgsConstructor;
import lombok.Data;


public class JwtAuthenticationResponse {
    private String token;

    // No-arg constructor
    public JwtAuthenticationResponse() {}

    // All-args constructor
    public JwtAuthenticationResponse(String token) {
        this.token = token;
    }
    // Getter
    public String getToken() {
        return token;
    }

    // Setter
    public void setToken(String token) {
        this.token = token;
    }
}
