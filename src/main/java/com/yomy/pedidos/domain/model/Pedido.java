package com.yomy.pedidos.domain.model;

import com.yomy.pedidos.domain.exception.ReglaNegocioException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Pedido {
    private Long id;
    private String codigoPedido;
    private Long clienteId;
    private EstadoPedido estado;
    private BigDecimal total;
    private LocalDateTime fechaCreacion;
    private LocalDate fechaEntregaEstimada;
    private List<DetallePedido> detalles;

    public Pedido(Long id, String codigoPedido, Long clienteId, EstadoPedido estado,
                  LocalDateTime fechaCreacion, LocalDate fechaEntregaEstimada,
                  List<DetallePedido> detalles) {
        if (clienteId == null) {
            throw new ReglaNegocioException("El pedido debe estar asociado a un cliente.");
        }
        if (detalles == null || detalles.isEmpty()) {
            throw new ReglaNegocioException("El pedido debe contener al menos un producto.");
        }
        if (fechaEntregaEstimada == null) {
            throw new ReglaNegocioException("La fecha estimada de entrega es obligatoria.");
        }
        this.id = id;
        this.codigoPedido = codigoPedido != null && !codigoPedido.isBlank()
                ? codigoPedido
                : "YOMY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.clienteId = clienteId;
        this.estado = estado != null ? estado : EstadoPedido.PENDIENTE;
        this.fechaCreacion = fechaCreacion != null ? fechaCreacion : LocalDateTime.now();
        this.fechaEntregaEstimada = fechaEntregaEstimada;
        this.detalles = new ArrayList<>(detalles);
        this.total = calcularTotal();
    }

    public BigDecimal calcularTotal() {
        return detalles.stream()
                .map(DetallePedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {
        if (!this.estado.puedeTransicionarA(nuevoEstado)) {
            throw new ReglaNegocioException(
                "Transición de estado no permitida: de " + this.estado + " a " + nuevoEstado
            );
        }
        this.estado = nuevoEstado;
    }

    public boolean esCancelacion() {
        return this.estado == EstadoPedido.CANCELADO;
    }

    public Long getId() { return id; }
    public String getCodigoPedido() { return codigoPedido; }
    public Long getClienteId() { return clienteId; }
    public EstadoPedido getEstado() { return estado; }
    public BigDecimal getTotal() { return total; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public LocalDate getFechaEntregaEstimada() { return fechaEntregaEstimada; }
    public List<DetallePedido> getDetalles() { return Collections.unmodifiableList(detalles); }
}
