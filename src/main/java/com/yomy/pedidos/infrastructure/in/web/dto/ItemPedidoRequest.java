package com.yomy.pedidos.infrastructure.in.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ItemPedidoRequest(
    @NotNull(message = "El productoId es obligatorio")
    Long productoId,

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    Integer cantidad,

    @Size(max = 300, message = "La nota de personalización no puede superar 300 caracteres")
    String notaPersonalizacion
) {}
