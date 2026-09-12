package com.saint.benjaminweb.service;

import com.saint.benjamin.common.request.ClientRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientService {
   // private final RegisteredClientRepository repository;

    public RegisteredClient register(ClientRequest request){
        RegisteredClient client = RegisteredClient.withId(UUID.randomUUID().toString())
                .clientId("")
                .clientName("")
                .clientSecret("").build();
        //repository.save(client);

       // client = repository.findByClientId("");
        return client;
    }
}
