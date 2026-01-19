package com.catserver.client;

import com.catserver.domain.FactResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FactClientTest {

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

    private FactClient factClient;

    @BeforeEach
    void setUp() {
        when(restClientBuilder.build()).thenReturn(restClient);
        doReturn(requestHeadersUriSpec).when(restClient).get();
        doReturn(requestHeadersSpec).when(requestHeadersUriSpec).uri(anyString());
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);

        factClient = new FactClient(restClientBuilder, "https://catfact.ninja/fact");
    }

    @Test
    void getFact_returnsFactText() {
        FactResponse factResponse = new FactResponse("Cats sleep 70% of their lives.");
        when(responseSpec.body(FactResponse.class)).thenReturn(factResponse);

        String result = factClient.getFact();

        assertEquals("Cats sleep 70% of their lives.", result);
    }

    @Test
    void getFact_throwsExceptionWhenResponseIsNull() {
        when(responseSpec.body(FactResponse.class)).thenReturn(null);

        assertThrows(RuntimeException.class, () -> factClient.getFact());
    }
}
