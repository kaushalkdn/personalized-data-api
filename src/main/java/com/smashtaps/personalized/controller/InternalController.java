package com.smashtaps.personalized.controller;

import com.smashtaps.personalized.dto.ProductMetadataDto;
import com.smashtaps.personalized.dto.ShopperShelfDto;
import com.smashtaps.personalized.service.IngestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal")
@RequiredArgsConstructor
public class InternalController {

    private final IngestionService ingestionService;

    @PostMapping("/product-metadata")
    public ResponseEntity<?> upsertProductMetadata(@Valid @RequestBody ProductMetadataDto dto) {
        ingestionService.saveProductMetadata(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/shopper-shelf")
    public ResponseEntity<?> upsertShopperShelf(@Valid @RequestBody ShopperShelfDto dto) {
        ingestionService.saveShopperShelf(dto);
        return ResponseEntity.ok().build();
    }
}
