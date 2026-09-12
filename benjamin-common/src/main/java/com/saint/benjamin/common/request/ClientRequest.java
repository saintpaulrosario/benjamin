package com.saint.benjamin.common.request;

import lombok.Data;

import java.util.Set;

@Data
public class ClientRequest {
    private String clientId;
    private String clientSecret;
    private Set<String> redirectUris;
    private Set<String> scopes;
    private Set<String> authenticationMethods;
    private Set<String> authorizationGrantTypes;
    private Set<String> certificates;
}
