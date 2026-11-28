package com.yomy.pedidos.infrastructure.in.web.dto;

import com.yomy.pedidos.domain.model.EstadoPedido;
import jakarta.validation.constraints.NotNull;

public record ActualizarEstadoPedidoRequest(
    @NotNull(message = "El nuevo estado del pedido es obligatorio")
    EstadoPedido estado
) {}
