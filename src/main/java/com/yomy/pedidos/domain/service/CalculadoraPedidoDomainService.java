package com.yomy.pedidos.domain.service;

import com.yomy.pedidos.domain.model.DetallePedido;
import java.math.BigDecimal;
import java.util.List;

public class CalculadoraPedidoDomainService {

    public BigDecimal calcularMontoTotal(List<DetallePedido> detalles) {
        if (detalles == null || detalles.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return detalles.stream()
                .map(DetallePedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int calcularTotalUnidades(List<DetallePedido> detalles) {
        if (detalles == null || detalles.isEmpty()) {
            return 0;
        }
        return detalles.stream()
                .mapToInt(DetallePedido::getCantidad)
                .sum();
    }
}
