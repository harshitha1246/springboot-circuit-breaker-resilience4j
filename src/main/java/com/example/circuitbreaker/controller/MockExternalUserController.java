package com.example.circuitbreaker.controller;

import com.example.circuitbreaker.dto.UserDTO;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/external-api/users")
public class MockExternalUserController {

    private static final Logger log = LoggerFactory.getLogger(MockExternalUserController.class);

    private final AtomicInteger requestCounter = new AtomicInteger();

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable String id) {
        int currentRequest = requestCounter.incrementAndGet();

        if (currentRequest <= 5) {
            log.warn("Mock external API failing request {} for user id={}", currentRequest, id);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Mock external API failure");
        }

        UserDTO user = new UserDTO(id, "User " + id, "user" + id + "@example.com");
        log.info("Mock external API returning success for user id={} on request {}", id, currentRequest);
        return ResponseEntity.ok(user);
    }
}
