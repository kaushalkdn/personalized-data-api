package com.smashtaps.personalized.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "shopper_shelf")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@IdClass(ShopperShelfId.class)
public class ShopperShelf {

    @Id
    @Column(name = "shopper_id", nullable = false)
    private String shopperId;

    @Id
    @Column(name = "product_id", nullable = false)
    private String productId;

    @Column(name = "relevancy_score", nullable = false)
    private double relevancyScore;

    @Column(name = "inserted_at", insertable = false, updatable = false)
    private OffsetDateTime insertedAt;
}
