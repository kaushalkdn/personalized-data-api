package com.smashtaps.personalized.service;

import com.smashtaps.personalized.dto.ProductMetadataDto;
import com.smashtaps.personalized.dto.ShopperShelfDto;
import com.smashtaps.personalized.model.ProductMetadata;
import com.smashtaps.personalized.model.ShopperShelf;
import com.smashtaps.personalized.repository.ProductMetadataRepository;
import com.smashtaps.personalized.repository.ShopperShelfJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IngestionService {

    private final ProductMetadataRepository metadataRepo;
    private final ShopperShelfJpaRepository shelfRepo;

    @Transactional
    public void saveProductMetadata(ProductMetadataDto dto) {
        ProductMetadata pm = ProductMetadata.builder()
                .productId(dto.getProductId())
                .category(dto.getCategory())
                .brand(dto.getBrand())
                .build();
        metadataRepo.save(pm);
    }

    @Transactional
    public void saveShopperShelf(ShopperShelfDto dto) {
        List<ShopperShelf> entities = dto.getShelf().stream().map(item ->
                ShopperShelf.builder()
                        .shopperId(dto.getShopperId())
                        .productId(item.getProductId())
                        .relevancyScore(item.getRelevancyScore())
                        .build()
        ).collect(Collectors.toList());
        shelfRepo.saveAll(entities);
    }
}
