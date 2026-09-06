package com.saint.benjamin.common.token;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TokenClaims {
    EMAIL("email"),
    EMAIL_VERIFIED("email_verified"),
    SKU("sku"),
    PHONE("phone"),
    PHONE_VERIFIED("phone_verifed"),
    ISSUER("issuer"),
    ACCOUNT_EXPIRED("account_expired"),
    TOKEN_TYPE("token_type");

    private final String name;
}
