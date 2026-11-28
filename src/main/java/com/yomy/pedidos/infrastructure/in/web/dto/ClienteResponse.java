package com.yomy.pedidos.infrastructure.in.web.dto;

import java.time.LocalDateTime;

public record ClienteResponse(
    Long id,
    String documento,
    String nombreCompleto,
    String telefono,
    String email,
    String direccion,
    LocalDateTime fechaRegistro
) {}
