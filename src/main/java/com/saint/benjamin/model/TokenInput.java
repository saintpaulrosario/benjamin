package com.saint.benjamin.model;

import lombok.Builder;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
@Builder
public class TokenInput {
    private UUID subject;
    private String issuer;
    private Map<TokenClaims,Object> claims;
    private TokenTypes type;
}
