package com.saint.benjamin.web.request;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AccountDetailRequest {
    private String phone;
    private String email;
    private String secret;
}
