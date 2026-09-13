package com.saint.benjaminweb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@RequiredArgsConstructor
public class Identifier extends Audit{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    @EqualsAndHashCode.Include
    private UUID id;

    @Column(name = "sku",nullable = false,unique = true)
    @EqualsAndHashCode.Include
    private UUID sku;

    @PrePersist
    public  void prePersist(){
        this.sku = UUID.randomUUID();
    }
}
