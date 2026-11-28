package com.yomy.pedidos.application.port.out;

import com.yomy.pedidos.domain.model.EstadoPedido;
import com.yomy.pedidos.domain.model.Pedido;
import java.util.List;
import java.util.Optional;

public interface PedidoRepositoryPort {
    Pedido guardar(Pedido pedido);
    Optional<Pedido> buscarPorId(Long id);
    List<Pedido> buscarConFiltros(EstadoPedido estado, Long clienteId);
}
