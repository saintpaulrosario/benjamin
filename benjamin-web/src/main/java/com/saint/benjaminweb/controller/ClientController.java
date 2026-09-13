package com.saint.benjaminweb.controller;

import com.saint.benjamin.common.request.ClientRequest;
import com.saint.benjamin.common.response.ClientResponse;
import com.saint.benjaminweb.entity.Client;
import com.saint.benjaminweb.service.ClientService;
import com.saint.common.web.response.ApiResult;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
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
    private final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<ApiResult<ClientResponse>> register(@RequestBody ClientRequest request){
       Client client = service.register(request);
       ClientResponse response = modelMapper.map(client,ClientResponse.class);
       ApiResult<ClientResponse> apiResult = ApiResult.<ClientResponse>builder()
               .payload(response)
               .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

}
