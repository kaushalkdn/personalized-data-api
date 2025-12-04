package com.smashtaps.personalized.service;

import com.smashtaps.personalized.dto.ProductMetadataDto;
import com.smashtaps.personalized.dto.ShopperShelfDto;
import com.smashtaps.personalized.model.ProductMetadata;
import com.smashtaps.personalized.repository.ProductMetadataRepository;
import com.smashtaps.personalized.repository.ShopperShelfJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

class IngestionServiceTest {

    private ProductMetadataRepository metadataRepo;
    private ShopperShelfJpaRepository shelfRepo;
    private IngestionService ingestionService;

    @BeforeEach
    void setUp() {
        metadataRepo = mock(ProductMetadataRepository.class);
        shelfRepo = mock(ShopperShelfJpaRepository.class);
        ingestionService = new IngestionService(metadataRepo, shelfRepo);
    }

    @Test
    void saveProductMetadata_callsRepoSave() {
        ProductMetadataDto dto = new ProductMetadataDto();
        dto.setProductId("P-1");
        dto.setCategory("CatA");
        dto.setBrand("BrandX");

        ingestionService.saveProductMetadata(dto);
        verify(metadataRepo, times(1)).save(any(ProductMetadata.class));
    }

    @Test
    void saveShopperShelf_savesEntities() {
        ShopperShelfDto dto = new ShopperShelfDto();
        dto.setShopperId("S1");
        ShopperShelfDto.ShelfItem it = new ShopperShelfDto.ShelfItem();
        it.setProductId("P1");
        it.setRelevancyScore(9.5);
        dto.setShelf(List.of(it));

        ingestionService.saveShopperShelf(dto);
        verify(shelfRepo, times(1)).saveAll(anyList());
    }
}
