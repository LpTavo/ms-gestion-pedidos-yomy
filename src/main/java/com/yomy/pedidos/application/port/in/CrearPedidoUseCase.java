package com.yomy.pedidos.application.port.in;

import com.yomy.pedidos.domain.model.Pedido;
import java.time.LocalDate;
import java.util.List;

public interface CrearPedidoUseCase {
    record ItemPedidoCommand(Long productoId, Integer cantidad, String notaPersonalizacion) {}

    record CrearPedidoCommand(
        Long clienteId,
        LocalDate fechaEntregaEstimada,
        List<ItemPedidoCommand> items
    ) {}

    Pedido crearPedido(CrearPedidoCommand command);
}
