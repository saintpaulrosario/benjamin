package com.saint.benjaminweb.controller;


import com.saint.benjamin.common.client.AccountClient;
import com.saint.benjamin.common.model.AuthSources;
import com.saint.benjamin.common.request.AccountRequest;
import com.saint.benjamin.common.token.TokenClaims;
import com.saint.benjamin.common.token.TokenInput;
import com.saint.benjamin.common.token.TokenResponse;
import com.saint.benjamin.common.token.TokenTypes;
import com.saint.benjaminweb.entity.Account;
import com.saint.benjaminweb.service.AccountService;
import com.saint.benjaminweb.service.TokenService;
import com.saint.common.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService service;
    private final ModelMapper mapper;
    private final TokenService tokenService;
    private final AccountClient accountClient;


    @PostMapping
    public ResponseEntity<ApiResult<TokenResponse>> create(@RequestBody AccountRequest request,
                                                           @RequestParam(name = "source",required = false) AuthSources source){

        AccountRequest accountRequest = new AccountRequest();
        accountRequest.setEmail(request.getEmail());
        accountRequest.setSecret(request.getSecret());
        ResponseEntity<ApiResult<TokenResponse>> clientResponse =  accountClient.create(accountRequest,source);

        if(HttpStatusCode.valueOf(201).equals(clientResponse.getStatusCode())){
            String identityToken = clientResponse.getBody().getPayload().getIdentityToken();
            String principal = null;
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

            String accessToken = tokenService.generateAccessToken(input);
            String refreshToken = tokenService.generateRefreshToken(input);
            String idToken = tokenService.generateIdToken(input);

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
        return clientResponse;
    }

}
