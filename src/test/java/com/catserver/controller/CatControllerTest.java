package com.catserver.controller;

import com.catserver.domain.CatResult;
import com.catserver.service.CatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CatController.class)
class CatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CatService catService;

    @Test
    void getCatImageAndFact_returns200WithResult() throws Exception {
        CatResult result = new CatResult("https://example.com/cat.jpg", "Cats are awesome");

        when(catService.getImageAndFact()).thenReturn(result);

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.imageUrl").value("https://example.com/cat.jpg"))
                .andExpect(jsonPath("$.fact").value("Cats are awesome"));
    }

    @Test
    void getCatImageAndFact_returns500WhenServiceFails() throws Exception {
        when(catService.getImageAndFact()).thenThrow(new RuntimeException("Service error"));

        mockMvc.perform(get("/"))
                .andExpect(status().isInternalServerError());
    }
}
