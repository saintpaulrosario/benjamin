package com.saint.benjaminweb.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "account", indexes = {
        @Index(name = "idx_account_id", columnList = "id"),
        @Index(name = "idx_account_sku", columnList = "sku"),
        @Index(name = "idx_account_email", columnList = "email"),
        @Index(name = "idx_account_phone", columnList = "phone"),
        @Index(name = "idx_account_accountexpired", columnList = "account_expired")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_account_id", columnNames = {"id"}),
        @UniqueConstraint(name = "uc_account_sku", columnNames = {"sku"}),
        @UniqueConstraint(name = "uc_account_email", columnNames = {"email"}),
})
@ToString
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
public class Account implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    private UUID id;

    @Column(nullable = false, unique = true, updatable = false, name = "sku")
    private UUID sku;

    @ToString.Exclude
    @Column(unique = true, name = "secret", nullable = false)
    private String secret;

    @Column(nullable = false, unique = true, name = "email")
    private String email;

    @Column(name = "phone",nullable = true)
    private String phone;

    @Column(name = "principal", unique = true,nullable = false)
    private String principal;

    // ✅ database defaults for booleans
    @Column(name = "account_expired", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean accountExpired;

    @Column(name = "credentials_expired", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean credentialsExpired ;

    @Column(name = "account_locked", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean accountLocked;

    @Column(name = "enabled", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 1")
    private boolean enabled;

    @Column(name = "email_verified", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean emailVerified;

    @Column(name = "phone_verified", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 0")
    private boolean phoneVerified;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return this.secret;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return !this.credentialsExpired;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !this.accountLocked;
    }

    @Override
    public boolean isAccountNonExpired() {
        return !this.accountExpired;
    }

    @PrePersist
    public void prepersist(){
        this.sku = UUID.randomUUID();
    }
}