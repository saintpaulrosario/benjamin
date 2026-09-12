package com.saint.benjamin.common.request;

import lombok.Data;

import java.time.Duration;

@Data
public class TokenSettingsRequest {
    private Duration authorisationTokenTimeToLive;
    private Duration accessTokenTimeToLive;
    private Duration refreshTokenTimeToLive;
    private Duration deviceCodeTimeToLive;
    private boolean reuseRefreshTokens;
    private String accessTokenFormat;
    private String refreshTokenFormat;
    private String identityTokenFormat;
    private String authorisationTokenFormat;
}
