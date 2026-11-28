package com.yomy.pedidos.infrastructure.out.persistence.repository;

import com.yomy.pedidos.domain.model.EstadoPedido;
import com.yomy.pedidos.infrastructure.out.persistence.entity.PedidoEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoJpaRepository extends JpaRepository<PedidoEntity, Long> {
    List<PedidoEntity> findByEstado(EstadoPedido estado);
    List<PedidoEntity> findByClienteId(Long clienteId);
    List<PedidoEntity> findByEstadoAndClienteId(EstadoPedido estado, Long clienteId);
}
