package com.yomy.pedidos.infrastructure.in.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record ProductoRequest(
    @NotBlank(message = "El SKU es obligatorio")
    @Size(max = 40, message = "El SKU no puede superar 40 caracteres")
    String sku,

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(max = 140, message = "El nombre no puede superar 140 caracteres")
    String nombre,

    @Size(max = 400, message = "La descripción no puede superar 400 caracteres")
    String descripcion,

    @NotNull(message = "El precio unitario es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio unitario debe ser mayor a cero")
    BigDecimal precioUnitario,

    @NotNull(message = "El stock disponible es obligatorio")
    @Min(value = 0, message = "El stock disponible no puede ser negativo")
    Integer stockDisponible,

    Boolean activo
) {}
