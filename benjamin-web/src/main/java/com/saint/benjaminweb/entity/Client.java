package com.saint.benjaminweb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Collection;
import java.util.UUID;

@Table(name = "client")
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class Client extends Identifier {

    @Column(name = "name",unique = true)
    private String name;

    @Column(name = "secret",unique = true)
    private String secret;
    //private Collection<NameSpace> namespaces;
   // private Collection<Scope> scopes;
    // list of client ip
}
