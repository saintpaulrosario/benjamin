package com.saint.benjamin.common.token;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class TokenResponse {
    private String accessToken;
    private String refreshToken;
    private String identityToken;
    private String authorisationToken;
}
