package com.example.paginated_api.service;

import com.example.paginated_api.model.ExternalUsersResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ExternalUserClient {
    private final WebClient webClient;
    private final String usersUrl;

    public ExternalUserClient(WebClient.Builder webClientBuilder,
                              @Value("${external.users.url}") String usersUrl) {
        this.webClient = webClientBuilder.build();
        this.usersUrl = usersUrl;
    }

    public ExternalUsersResponse fetchAllUsers() {
        try {
            return webClient.get()
                    .uri(usersUrl)
                    .retrieve()
                    .bodyToMono(ExternalUsersResponse.class)
                    .block(); // block karena service kita sync; boleh juga buat service reactive
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch external users", e);
        }
    }
}

