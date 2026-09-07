package com.saint.benjamin.common.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum AuthSources {
    GOOGLE("google"),FACEBOOK("facebook");

    private final String name;
}
