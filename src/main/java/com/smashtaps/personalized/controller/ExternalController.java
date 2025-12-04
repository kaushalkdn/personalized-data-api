package com.smashtaps.personalized.controller;

import com.smashtaps.personalized.dto.ProductResponseDto;
import com.smashtaps.personalized.service.QueryService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/external")
@RequiredArgsConstructor
public class ExternalController {

    private final QueryService queryService;

    @GetMapping("/shopper/{shopperId}/products")
    public ResponseEntity<List<ProductResponseDto>> getProductsByShopper(
            @PathVariable String shopperId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String brand,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {

        if (shopperId == null || shopperId.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        List<ProductResponseDto> products = queryService.getProductsForShopper(shopperId, category, brand, limit);
        return ResponseEntity.ok(products);
    }
}
