package com.yomy.pedidos.infrastructure.out.persistence.repository;

import com.yomy.pedidos.infrastructure.out.persistence.entity.ProductoEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoJpaRepository extends JpaRepository<ProductoEntity, Long> {
    Optional<ProductoEntity> findBySku(String sku);
}
