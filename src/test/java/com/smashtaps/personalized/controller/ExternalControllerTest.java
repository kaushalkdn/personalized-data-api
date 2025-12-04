package com.smashtaps.personalized.controller;

import com.smashtaps.personalized.dto.ProductResponseDto;
import com.smashtaps.personalized.service.QueryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ExternalController.class)
class ExternalControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    QueryService queryService;

    @Test
    void getProductsByShopper_returnsOk() throws Exception {
        ProductResponseDto dto = new ProductResponseDto("P-1", 9.5, "CatA", "BrandX");
        when(queryService.getProductsForShopper("S1", null, null, 10)).thenReturn(List.of(dto));

        mockMvc.perform(get("/external/shopper/S1/products").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].productId").value("P-1"));
    }
}
