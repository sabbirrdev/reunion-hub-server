package com.msrtechnologiesbd.ReUnionHub.security;

import lombok.Getter;

@Getter
public class JwtAuthenticationException extends RuntimeException {

    private final String messageBn;

    public JwtAuthenticationException(String message, String messageBn) {
        super(message);
        this.messageBn = messageBn;
    }

}
