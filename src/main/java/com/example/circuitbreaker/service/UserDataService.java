package com.example.circuitbreaker.service;

import com.example.circuitbreaker.dto.UserDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class UserDataService {

    private static final Logger log = LoggerFactory.getLogger(UserDataService.class);

    private final RestTemplate restTemplate;
    private final String externalBaseUrl;

    public UserDataService(RestTemplate restTemplate, @Value("${app.external-base-url}") String externalBaseUrl) {
        this.restTemplate = restTemplate;
        this.externalBaseUrl = externalBaseUrl;
    }

    @CircuitBreaker(name = "userService", fallbackMethod = "getFallbackUserData")
    public UserDTO fetchUser(String id) {
        String url = externalBaseUrl + "/" + id;
        ResponseEntity<UserDTO> response = restTemplate.getForEntity(url, UserDTO.class);
        UserDTO user = response.getBody();

        if (Objects.isNull(user)) {
            throw new RestClientException("External service returned an empty body");
        }

        return user;
    }

    public UserDTO getFallbackUserData(String id, Throwable throwable) {
        log.warn("Returning fallback user for id={} because external call failed: {}", id, throwable.getMessage());
        return new UserDTO(id, "Default User", "default@example.com");
    }
}
