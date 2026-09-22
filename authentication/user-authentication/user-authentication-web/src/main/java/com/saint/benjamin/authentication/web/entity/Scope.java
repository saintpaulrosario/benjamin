package com.saint.benjamin.authentication.web.entity;

import com.saint.benjamin.authentication.user.entity.Identifier;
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
public class Scope extends Identifier {
    private String name;
}
