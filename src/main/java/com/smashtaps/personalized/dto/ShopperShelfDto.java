package com.smashtaps.personalized.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class ShopperShelfDto {
    @NotBlank
    private String shopperId;
    @NotNull
    private List<ShelfItem> shelf;

    @Data
    public static class ShelfItem {
        @NotBlank
        private String productId;
        @NotNull
        private Double relevancyScore;
    }
}
