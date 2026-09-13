package com.saint.benjaminweb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Collection;
import java.util.UUID;

@Table(name = "namespace")
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class NameSpace extends Identifier {
    private String name;
    //private Collection<DistinguishedName> distinguishedNames;
}
