package com.yomy.pedidos.infrastructure.in.web.dto;

import java.math.BigDecimal;

public record ProductoResponse(
    Long id,
    String sku,
    String nombre,
    String descripcion,
    BigDecimal precioUnitario,
    Integer stockDisponible,
    Boolean activo
) {}
