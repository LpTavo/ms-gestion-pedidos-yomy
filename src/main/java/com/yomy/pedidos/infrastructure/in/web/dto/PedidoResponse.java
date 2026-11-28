package com.yomy.pedidos.infrastructure.in.web.dto;

import com.yomy.pedidos.domain.model.EstadoPedido;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
    Long id,
    String codigoPedido,
    Long clienteId,
    EstadoPedido estado,
    BigDecimal total,
    LocalDateTime fechaCreacion,
    LocalDate fechaEntregaEstimada,
    List<DetallePedidoResponse> detalles
) {}
