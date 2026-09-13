package com.saint.benjaminweb.service;

import com.saint.benjamin.common.request.ClientRequest;
import com.saint.benjaminweb.entity.Client;
import com.saint.benjaminweb.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientService {
   private final ClientRepository repository;
   private final PasswordEncoder passwordEncoder;

    public Client register(ClientRequest request){
        String secret = passwordEncoder.encode(request.getSecret());
        Client client = Client.builder()
                .name(request.getName())
                .secret(secret)
                .build();

       client = repository.save(client);
        return client;
    }
}
