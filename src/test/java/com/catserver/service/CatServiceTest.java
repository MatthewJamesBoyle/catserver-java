package com.catserver.service;

import com.catserver.domain.CatResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CatServiceTest {

    @Mock
    private ImageGetter imageGetter;

    @Mock
    private FactGetter factGetter;

    private CatService catService;

    @BeforeEach
    void setUp() {
        catService = new CatService(imageGetter, factGetter);
    }

    @Test
    void getImageAndFact_returnsResultWhenBothSucceed() {
        String expectedImage = "https://example.com/cat.jpg";
        String expectedFact = "Cats sleep 70% of their lives.";

        when(imageGetter.getImage()).thenReturn(expectedImage);
        when(factGetter.getFact()).thenReturn(expectedFact);

        CatResult result = catService.getImageAndFact();

        assertNotNull(result);
        assertEquals(expectedImage, result.imageUrl());
        assertEquals(expectedFact, result.fact());
    }

    @Test
    void getImageAndFact_throwsExceptionWhenImageGetterFails() {
        when(imageGetter.getImage()).thenThrow(new RuntimeException("Image service error"));
        when(factGetter.getFact()).thenReturn("Some fact");

        assertThrows(RuntimeException.class, () -> catService.getImageAndFact());
    }

    @Test
    void getImageAndFact_throwsExceptionWhenFactGetterFails() {
        when(imageGetter.getImage()).thenReturn("https://example.com/cat.jpg");
        when(factGetter.getFact()).thenThrow(new RuntimeException("Fact service error"));

        assertThrows(RuntimeException.class, () -> catService.getImageAndFact());
    }
}
