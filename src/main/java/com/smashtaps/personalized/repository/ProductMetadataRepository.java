package com.smashtaps.personalized.repository;

import com.smashtaps.personalized.model.ProductMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductMetadataRepository extends JpaRepository<ProductMetadata, String> {
}
