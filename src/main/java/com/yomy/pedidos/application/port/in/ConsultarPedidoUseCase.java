package com.yomy.pedidos.application.port.in;

import com.yomy.pedidos.domain.model.EstadoPedido;
import com.yomy.pedidos.domain.model.Pedido;
import java.util.List;

public interface ConsultarPedidoUseCase {
    Pedido obtenerPorId(Long id);
    List<Pedido> listarPedidos(EstadoPedido estado, Long clienteId);
}
