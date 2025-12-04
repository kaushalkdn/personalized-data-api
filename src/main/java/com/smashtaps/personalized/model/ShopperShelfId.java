package com.smashtaps.personalized.model;

import java.io.Serializable;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShopperShelfId implements Serializable {
    private String shopperId;
    private String productId;
}
