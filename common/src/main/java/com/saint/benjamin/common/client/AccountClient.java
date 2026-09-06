package com.saint.benjamin.common.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;
@FeignClient(name = "${benjamin}", url = "${client.benjamin.url}")
@Component
public interface AccountClient {

    @PostMapping("/account")
    ResponseEntity<Map<String,Object>> create(@RequestBody Map<String,Object> request);
}
