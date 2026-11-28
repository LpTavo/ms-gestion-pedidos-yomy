package com.yomy.pedidos.application.port.in;

import com.yomy.pedidos.domain.model.EstadoPedido;
import com.yomy.pedidos.domain.model.Pedido;

public interface ActualizarEstadoPedidoUseCase {
    Pedido actualizarEstado(Long pedidoId, EstadoPedido nuevoEstado);
}
