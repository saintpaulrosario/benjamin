package com.saint.benjamin.web.controller;

import com.saint.benjamin.entity.Account;
import com.saint.benjamin.model.TokenInput;
import com.saint.benjamin.service.AccountService;
import com.saint.benjamin.service.TokenService;
import com.saint.benjamin.web.request.AuthenticateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("authentication")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AccountService accountService;
    private final TokenService tokenService;

    @PostMapping
    public ResponseEntity authenticate(@RequestBody @Valid AuthenticateRequest request){
        Authentication authentication = new UsernamePasswordAuthenticationToken(request.getPrincipal(),request.getSecret());
        authentication = accountService.authenticate(authentication);
        Account account = (Account) authentication.getDetails();

        Map<String,Object> claims = new HashMap<>();
        claims.put("email",account.getEmail());
        TokenInput input = TokenInput.builder()
                .issuer("com.saint.benjamin")
                .subject("com.saint.kris")
                .claims(claims)
                .build();
        tokenService.generateAccessToken(input);
        return null;
    }
}
