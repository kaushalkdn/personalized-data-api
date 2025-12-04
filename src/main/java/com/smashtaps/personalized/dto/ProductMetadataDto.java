package com.smashtaps.personalized.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductMetadataDto {
    @NotBlank
    private String productId;
    private String category;
    private String brand;
}
