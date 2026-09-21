package com.saint.benjamin.authentication.user.controller;

import com.saint.benjamin.authentication.user.entity.Account;
import com.saint.benjamin.authentication.user.service.AccountService;
import com.saint.benjamin.authentication.user.service.JwtTokenService;
import com.saint.benjamin.common.request.AuthenticateRequest;
import com.saint.benjamin.common.token.TokenInput;
import com.saint.benjamin.common.token.TokenResponse;
import com.saint.common.web.response.ApiResult;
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
    private final JwtTokenService jwtTokenService;

    @PostMapping
    public ResponseEntity<ApiResult<TokenResponse>> authenticate(@RequestBody @Valid AuthenticateRequest request){
        Authentication authentication = new UsernamePasswordAuthenticationToken(request.getPrincipal(),request.getSecret());
        authentication = accountService.authenticate(authentication);
        Account account = (Account) authentication.getDetails();

        Map<String,Object> claims = new HashMap<>();
        claims.put("email",account.getEmail());
        TokenInput input = TokenInput.builder()
                //.issuer("com.saint.benjamin")
                //.subject("com.saint.kris")
                //.claims(claims)
                .build();

        String accessToken = jwtTokenService.generateAccessToken(input);
        String refreshToken = jwtTokenService.generateRefreshToken(input);


        TokenResponse payload = TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();

        ApiResult<TokenResponse> apiResult = ApiResult.<TokenResponse>builder()
                .payload(payload)
                .build();

        return ResponseEntity.ok(apiResult);
    }
}
