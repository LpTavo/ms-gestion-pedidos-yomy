package com.yomy.pedidos.infrastructure.out.persistence.adapter;

import com.yomy.pedidos.application.port.out.PedidoRepositoryPort;
import com.yomy.pedidos.domain.model.EstadoPedido;
import com.yomy.pedidos.domain.model.Pedido;
import com.yomy.pedidos.infrastructure.out.persistence.entity.PedidoEntity;
import com.yomy.pedidos.infrastructure.out.persistence.mapper.PersistenceMapper;
import com.yomy.pedidos.infrastructure.out.persistence.repository.PedidoJpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class PedidoPersistenceAdapter implements PedidoRepositoryPort {

    private final PedidoJpaRepository pedidoJpaRepository;
    private final PersistenceMapper mapper;

    public PedidoPersistenceAdapter(PedidoJpaRepository pedidoJpaRepository, PersistenceMapper mapper) {
        this.pedidoJpaRepository = pedidoJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        PedidoEntity saved = pedidoJpaRepository.save(mapper.toPedidoEntity(pedido));
        return mapper.toPedidoDomain(saved);
    }

    @Override
    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoJpaRepository.findById(id).map(mapper::toPedidoDomain);
    }

    @Override
    public List<Pedido> buscarConFiltros(EstadoPedido estado, Long clienteId) {
        List<PedidoEntity> entities;
        if (estado != null && clienteId != null) {
            entities = pedidoJpaRepository.findByEstadoAndClienteId(estado, clienteId);
        } else if (estado != null) {
            entities = pedidoJpaRepository.findByEstado(estado);
        } else if (clienteId != null) {
            entities = pedidoJpaRepository.findByClienteId(clienteId);
        } else {
            entities = pedidoJpaRepository.findAll();
        }
        return entities.stream().map(mapper::toPedidoDomain).toList();
    }
}
