package com.yomy.pedidos.infrastructure.in.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

public record PedidoRequest(
    @NotNull(message = "El clienteId es obligatorio")
    Long clienteId,

    @NotNull(message = "La fecha de entrega estimada es obligatoria")
    @FutureOrPresent(message = "La fecha de entrega estimada no puede estar en el pasado")
    LocalDate fechaEntregaEstimada,

    @NotEmpty(message = "El pedido debe incluir al menos un ítem")
    @Valid
    List<ItemPedidoRequest> items
) {}
