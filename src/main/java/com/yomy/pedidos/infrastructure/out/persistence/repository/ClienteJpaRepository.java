package com.yomy.pedidos.infrastructure.out.persistence.repository;

import com.yomy.pedidos.infrastructure.out.persistence.entity.ClienteEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, Long> {
    Optional<ClienteEntity> findByDocumento(String documento);
}
