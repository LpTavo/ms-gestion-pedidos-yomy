package com.yomy.pedidos.domain.model;

import com.yomy.pedidos.domain.exception.ReglaNegocioException;
import java.math.BigDecimal;

public class DetallePedido {
    private Long id;
    private Long productoId;
    private String nombreProducto;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private String notaPersonalizacion;
    private BigDecimal subtotal;

    public DetallePedido(Long id, Long productoId, String nombreProducto, Integer cantidad,
                         BigDecimal precioUnitario, String notaPersonalizacion) {
        if (productoId == null) {
            throw new ReglaNegocioException("Cada ítem del pedido debe referenciar un producto válido.");
        }
        if (cantidad == null || cantidad <= 0) {
            throw new ReglaNegocioException("La cantidad de cada ítem debe ser mayor a cero.");
        }
        if (precioUnitario == null || precioUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ReglaNegocioException("El precio unitario del ítem debe ser mayor a cero.");
        }
        this.id = id;
        this.productoId = productoId;
        this.nombreProducto = nombreProducto != null ? nombreProducto : "";
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.notaPersonalizacion = notaPersonalizacion != null ? notaPersonalizacion.trim() : "Sin personalización adicional";
        this.subtotal = precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }

    public Long getId() { return id; }
    public Long getProductoId() { return productoId; }
    public String getNombreProducto() { return nombreProducto; }
    public Integer getCantidad() { return cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public String getNotaPersonalizacion() { return notaPersonalizacion; }
    public BigDecimal getSubtotal() { return subtotal; }
}
