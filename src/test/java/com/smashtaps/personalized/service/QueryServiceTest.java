package com.smashtaps.personalized.service;

import com.smashtaps.personalized.dto.ProductResponseDto;
import com.smashtaps.personalized.repository.ShopperShelfRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class QueryServiceTest {

    private ShopperShelfRepository repo;
    private QueryService queryService;

    @BeforeEach
    void setUp() {
        repo = mock(ShopperShelfRepository.class);
        queryService = new QueryService(repo);
    }

    @Test
    void mapsObjectArrayRowsToDto() {
        Object[] row1 = new Object[]{"P-1", 12.5, "CatA", "BrandX"};
        Object[] row2 = new Object[]{"P-2", 7.0, null, "BrandY"};
        when(repo.findTopProductsByShopperWithFiltersNative(anyString(), any(), any(), anyInt()))
                .thenReturn(List.of(row1, row2));

        List<ProductResponseDto> result = queryService.getProductsForShopper("S1", null, null, 10);

        assertEquals(2, result.size());
        assertEquals("P-1", result.get(0).getProductId());
        assertEquals(12.5, result.get(0).getRelevancyScore());
        assertEquals("CatA", result.get(0).getCategory());
        assertNull(result.get(1).getCategory());

        verify(repo, times(1)).findTopProductsByShopperWithFiltersNative(anyString(), any(), any(), anyInt());
    }
}
