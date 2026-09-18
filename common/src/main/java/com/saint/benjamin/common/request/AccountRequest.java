package com.saint.benjamin.common.request;

import com.saint.benjamin.common.model.Principal;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AccountRequest {
    @NotBlank(message = "email is required")
    private Principal email;

    private Principal phone;

    @NotBlank(message = "secret is required")
    private String secret;
    private String type;
}
