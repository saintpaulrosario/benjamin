package com.saint.benjamin.authentication.web.controller;

import com.saint.benjamin.authentication.web.service.JwtTokenService;
import com.saint.common.web.response.ApiResult;
import io.jsonwebtoken.Claims;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("token")
@RequiredArgsConstructor
public class TokenController {
    private final JwtTokenService jwtTokenService;

    public void generate(){

    }

    public void validate(){

    }

    public void revoke(){

    }

    @PostMapping("parse")
    public ResponseEntity<ApiResult<Claims>> parse(@RequestBody @NotBlank(message = "token must be provided") String token){
       Claims claims = jwtTokenService.getClaims(token);

        ApiResult<Claims> apiResult = ApiResult.<Claims>builder()
                .payload(claims)
                .build();
        return ResponseEntity.ok(apiResult);
    }
}
