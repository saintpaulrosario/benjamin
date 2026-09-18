package com.saint.benjamin.authentication.user.repository;

import com.saint.benjamin.authentication.user.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
    boolean existsByEmail(String text);

    Optional<UserDetails> findByEmail(String principal);

}
