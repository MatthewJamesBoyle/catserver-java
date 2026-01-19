package com.catserver.client;

import com.catserver.domain.ImageResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ImageClientTest {

    @Mock
    private RestClient.Builder restClientBuilder;

    @Mock
    private RestClient restClient;

    @Mock
    private RestClient.RequestHeadersUriSpec requestHeadersUriSpec;

    @Mock
    private RestClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private RestClient.ResponseSpec responseSpec;

    private ImageClient imageClient;

    @BeforeEach
    void setUp() {
        when(restClientBuilder.build()).thenReturn(restClient);
        doReturn(requestHeadersUriSpec).when(restClient).get();
        doReturn(requestHeadersSpec).when(requestHeadersUriSpec).uri(anyString());
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);

        imageClient = new ImageClient(restClientBuilder, "https://api.thecatapi.com/v1/images/search");
    }

    @Test
    @SuppressWarnings("unchecked")
    void getImage_returnsImageUrl() {
        List<ImageResponse> imageResponses = List.of(
                new ImageResponse("https://cdn2.thecatapi.com/images/y61B6bFCh.jpg")
        );
        when(responseSpec.body(any(ParameterizedTypeReference.class))).thenReturn(imageResponses);

        String result = imageClient.getImage();

        assertEquals("https://cdn2.thecatapi.com/images/y61B6bFCh.jpg", result);
    }

    @Test
    @SuppressWarnings("unchecked")
    void getImage_throwsExceptionWhenResponseIsNull() {
        when(responseSpec.body(any(ParameterizedTypeReference.class))).thenReturn(null);

        assertThrows(RuntimeException.class, () -> imageClient.getImage());
    }

    @Test
    @SuppressWarnings("unchecked")
    void getImage_throwsExceptionWhenResponseIsEmpty() {
        when(responseSpec.body(any(ParameterizedTypeReference.class))).thenReturn(Collections.emptyList());

        assertThrows(RuntimeException.class, () -> imageClient.getImage());
    }
}
