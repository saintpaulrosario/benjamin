package com.saint.benjamin.authentication.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Table(name = "distinguished_name")
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class DistinguishedName extends Identifier {
    private String name;
    private String organisation;
    private String organisationUnit;
    private String state;
    private String locality;
}
