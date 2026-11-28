package com.yomy.pedidos.infrastructure.in.web.dto;

import java.math.BigDecimal;

public record DetallePedidoResponse(
    Long id,
    Long productoId,
    String nombreProducto,
    Integer cantidad,
    BigDecimal precioUnitario,
    String notaPersonalizacion,
    BigDecimal subtotal
) {}
