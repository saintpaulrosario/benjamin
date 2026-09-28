package com.saint.benjamin.authentication.web.controller;


import com.saint.benjamin.authentication.web.entity.Account;
import com.saint.benjamin.authentication.web.service.AccountService;
import com.saint.benjamin.authentication.web.service.JwtTokenService;
import com.saint.benjamin.common.request.AccountRequest;
import com.saint.benjamin.common.token.TokenClaims;
import com.saint.benjamin.common.token.TokenInput;
import com.saint.benjamin.common.token.TokenResponse;
import com.saint.benjamin.common.token.TokenTypes;
import com.saint.common.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService service;
    private final ModelMapper mapper;
    private final JwtTokenService jwtTokenService;

    @PostMapping
    public ResponseEntity<ApiResult<TokenResponse>> create(@RequestBody AccountRequest request){

        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setEmail(request.getEmail());
        accountRequest.setSecret(request.getSecret());

        Account account = service.add(request.getEmail(),request.getPhone(),request.getSecret());


        Map<TokenClaims,Object> claims = new HashMap<>();
        claims.put(TokenClaims.EMAIL,account.getEmail());
        claims.put(TokenClaims.EMAIL_VERIFIED,account.isEmailVerified());
        claims.put(TokenClaims.SKU,account.getSku());
        claims.put(TokenClaims.ACCOUNT_EXPIRED,account.isAccountExpired());
        claims.put(TokenClaims.PHONE,account.getPhone());
        TokenInput input = TokenInput.builder()
                .subject(account.getSku())
                .type(TokenTypes.ID_TOKEN)
                .claims(claims)
                .issuer("Kris LLC")
                .build();

        String accessToken = jwtTokenService.generateAccessToken(input);
        String refreshToken = jwtTokenService.generateRefreshToken(input);
        String idToken = jwtTokenService.generateIdToken(input);

        TokenResponse response = TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .identityToken(idToken)
                .build();

        ApiResult apiResult = ApiResult.builder()
                .payload(response)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);


    }

}
