package com.catserver.client;

import com.catserver.domain.FactResponse;
import com.catserver.service.FactGetter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class FactClient implements FactGetter {

    private final RestClient restClient;
    private final String factUrl;

    public FactClient(RestClient.Builder restClientBuilder,
                      @Value("${catserver.fact.url}") String factUrl) {
        this.restClient = restClientBuilder.build();
        this.factUrl = factUrl;
    }

    @Override
    public String getFact() {
        FactResponse response = restClient.get()
                .uri(factUrl)
                .retrieve()
                .body(FactResponse.class);

        if (response == null) {
            throw new RuntimeException("Failed to get fact response");
        }

        return response.fact();
    }
}
