package com.saint.benjamin.common.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Set;

@Data
public class ClientRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "secret is required")
    private String secret;
    private Set<String> redirectUris;
    private Set<String> scopes;
    private Set<String> authenticationMethods;
    private Set<String> authorizationGrantTypes;
    private Set<String> certificates;
}
