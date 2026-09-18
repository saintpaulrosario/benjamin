package com.saint.benjamin.authentication.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Table(name = "redirect")
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class RedirectUrl extends Identifier {
    private String name;
    private String url;
    private String action;
}
