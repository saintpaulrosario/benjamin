package com.saint.benjamin.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AuthType {
    RSA ("rsa"),
        USERNAME_PASSWORD("username_password"),
            SAML("saml"),
                JWT("jwt");

    private final String value;
}
