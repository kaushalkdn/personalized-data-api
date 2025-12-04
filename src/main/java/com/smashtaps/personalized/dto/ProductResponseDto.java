package com.smashtaps.personalized.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductResponseDto {
    private String productId;
    private double relevancyScore;
    private String category;
    private String brand;
}
