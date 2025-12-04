package com.smashtaps.personalized.repository;

import com.smashtaps.personalized.model.ShopperShelf;
import com.smashtaps.personalized.model.ShopperShelfId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShopperShelfJpaRepository extends JpaRepository<ShopperShelf, ShopperShelfId> {
}
