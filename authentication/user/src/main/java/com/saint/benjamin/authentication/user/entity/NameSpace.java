package com.saint.benjamin.authentication.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Table(name = "namespace")
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class NameSpace extends Identifier {
    private String name;
    //private Collection<DistinguishedName> distinguishedNames;
}
