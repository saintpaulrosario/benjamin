package com.saint.benjaminweb.controller;

import com.saint.benjamin.common.request.ClientRequest;
import com.saint.benjaminweb.service.ClientService;
import com.saint.common.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("client")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService service;

    @PostMapping
    public ResponseEntity<ApiResult<Object>> register(@RequestBody ClientRequest request){
        return null;
    }

}
