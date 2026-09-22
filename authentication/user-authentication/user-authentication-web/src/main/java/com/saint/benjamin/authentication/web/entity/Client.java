package com.saint.benjamin.authentication.web.entity;

import com.saint.benjamin.authentication.user.entity.Identifier;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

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
