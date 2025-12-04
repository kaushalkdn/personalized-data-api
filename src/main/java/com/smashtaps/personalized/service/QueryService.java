package com.smashtaps.personalized.service;

import com.smashtaps.personalized.dto.ProductResponseDto;
import com.smashtaps.personalized.repository.ShopperShelfRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QueryService {

    private final ShopperShelfRepository repo;

    public List<ProductResponseDto> getProductsForShopper(String shopperId, String category, String brand, int limit) {
        List<Object[]> rows = repo.findTopProductsByShopperWithFiltersNative(shopperId, category, brand, limit);
        return rows.stream().map(row -> {
            String productId = (String) row[0];
            Double relevancy = row[1] instanceof Number ? ((Number) row[1]).doubleValue() : Double.parseDouble(row[1].toString());
            String cat = row[2] != null ? row[2].toString() : null;
            String br = row[3] != null ? row[3].toString() : null;
            return new ProductResponseDto(productId, relevancy, cat, br);
        }).collect(Collectors.toList());
    }
}
