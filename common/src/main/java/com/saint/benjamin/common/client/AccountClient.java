package com.saint.benjamin.common.client;

import com.saint.benjamin.common.model.AuthSources;
import com.saint.benjamin.common.request.AccountRequest;
import com.saint.benjamin.common.token.TokenResponse;
import com.saint.common.core.response.ApiResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;
@FeignClient(name = "${benjamin}", url = "${client.benjamin.url}")
@Component
public interface AccountClient {

    @PostMapping("/account")
    public ResponseEntity<ApiResult<TokenResponse>> create(@RequestBody AccountRequest request, @RequestParam(name = "source",required = false) AuthSources source);
}
