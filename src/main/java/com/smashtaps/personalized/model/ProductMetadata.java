package com.smashtaps.personalized.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "product_metadata")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductMetadata {
    @Id
    @Column(name = "product_id", nullable = false)
    private String productId;

    @Column(name = "category")
    private String category;

    @Column(name = "brand")
    private String brand;
}
