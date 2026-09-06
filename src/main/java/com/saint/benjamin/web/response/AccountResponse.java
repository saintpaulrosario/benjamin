package com.saint.benjamin.web.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {
    private String email;

    private String phone;

    private boolean accountExpired;
    private boolean credentialsExpired;

    private boolean accountLocked;
    private boolean enabled;
    private boolean emailVerified;

    private boolean phoneVerified;
    private Integer version;
    private LocalDateTime created;
    private LocalDateTime modified;
    private String createdBy;
    private String lastModifiedBy;
}
