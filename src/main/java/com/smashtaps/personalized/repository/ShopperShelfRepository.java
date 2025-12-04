package com.smashtaps.personalized.repository;

import com.smashtaps.personalized.model.ShopperShelf;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ShopperShelfRepository extends Repository<ShopperShelf, Long> {

    @Query(value = """
        SELECT ss.product_id as productId, ss.relevancy_score as relevancyScore,
               pm.category as category, pm.brand as brand
        FROM shopper_shelf ss
        LEFT JOIN product_metadata pm ON pm.product_id = ss.product_id
        WHERE ss.shopper_id = :shopperId
          AND (:category IS NULL OR pm.category = :category)
          AND (:brand IS NULL OR pm.brand = :brand)
        ORDER BY ss.relevancy_score DESC
        LIMIT :limit
        """, nativeQuery = true)
    List<Object[]> findTopProductsByShopperWithFiltersNative(
            @Param("shopperId") String shopperId,
            @Param("category") String category,
            @Param("brand") String brand,
            @Param("limit") int limit);

    // Save methods using Spring Data JPA repository patterns (we'll use JpaRepository through other interfaces)
}
