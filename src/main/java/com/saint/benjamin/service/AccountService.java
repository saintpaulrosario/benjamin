package com.saint.benjamin.service;

import com.saint.benjamin.entity.Account;
import com.saint.benjamin.repository.AccountRepository;
import com.saint.benjamin.web.model.Principal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AccountStatusUserDetailsChecker;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.UUID;


@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService implements UserDetailsService, AuthenticationManager, UserDetailsPasswordService {
    private final PasswordEncoder passwordEncoder;
    private final AccountRepository repository;
    private final UserDetailsChecker accountStatusUserDetailsChecker;


    public Account add(Principal email, Principal phone, String secret) {
        boolean exist = repository.existsByEmail(email.getText());
        if(exist){
            throw new RuntimeException("account already exist");
        }

        String password = passwordEncoder.encode(secret);
        Account account = Account.builder()
                .email(email.getText())
                .phone(phone.getText())
                .secret(password)
                .build();

        account = repository.save(account);
        return account;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        var account = (Account) this.loadUserByUsername(authentication.getName());
        var secret = (String) authentication.getCredentials();
        if(!passwordEncoder.matches(secret, account.getPassword())) {
            throw new BadCredentialsException("Bad credentials");
        }
        accountStatusUserDetailsChecker.check(account);
        if(!account.isEmailVerified()){
            throw new RuntimeException("account not verified");
           // throw new AccountNotVerifiedException("Account is verified");
        }

        var authResult = new UsernamePasswordAuthenticationToken(account.getSku(), null, account.getAuthorities());
        authResult.setDetails(account);
        authResult.setAuthenticated(true);
        return authResult;
    }

    public boolean updatedEmailVerificationStatus(String email,boolean verified) {
       // int numRowsUpdated = accountRepository.updateEmailVerifiedByEmailIgnoreCase(verified, email);
        return false;
    }

    @Override
    public UserDetails updatePassword(UserDetails user, String newPassword) {
        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String principal) throws UsernameNotFoundException {
        return repository.findByEmail(principal).orElseThrow(() -> new UsernameNotFoundException(principal));
    }

}

