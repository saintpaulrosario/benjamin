package com.saint.benjamin.common.token;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TokenTypes {
    ACCESS_TOKEN("access_token"),
    REFRESH_TOKEN("refresh_token"),
    ID_TOKEN("identity_token"),
    EXCHANGE_TOKEN("exchange_token");
    private final String name;
}
