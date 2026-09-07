package com.saint.benjamin.common.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Principal {
    private boolean primary;

    @NotBlank(message = "text is required for principal")
    private String text;
}