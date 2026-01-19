package com.catserver.client;

import com.catserver.domain.ImageResponse;
import com.catserver.service.ImageGetter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class ImageClient implements ImageGetter {

    private final RestClient restClient;
    private final String imageUrl;

    public ImageClient(RestClient.Builder restClientBuilder,
                       @Value("${catserver.image.url}") String imageUrl) {
        this.restClient = restClientBuilder.build();
        this.imageUrl = imageUrl;
    }

    @Override
    public String getImage() {
        List<ImageResponse> response = restClient.get()
                .uri(imageUrl)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        if (response == null || response.isEmpty()) {
            throw new RuntimeException("No image returned from API");
        }

        return response.get(0).url();
    }
}
