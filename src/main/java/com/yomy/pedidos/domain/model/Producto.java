package com.yomy.pedidos.domain.model;

import com.yomy.pedidos.domain.exception.ReglaNegocioException;
import com.yomy.pedidos.domain.exception.StockInsuficienteException;
import java.math.BigDecimal;
import java.util.Objects;

public class Producto {
    private Long id;
    private String sku;
    private String nombre;
    private String descripcion;
    private BigDecimal precioUnitario;
    private Integer stockDisponible;
    private Boolean activo;

    public Producto(Long id, String sku, String nombre, String descripcion,
                    BigDecimal precioUnitario, Integer stockDisponible, Boolean activo) {
        validarDatos(sku, nombre, precioUnitario, stockDisponible);
        this.id = id;
        this.sku = sku.trim().toUpperCase();
        this.nombre = nombre.trim();
        this.descripcion = descripcion != null ? descripcion.trim() : "";
        this.precioUnitario = precioUnitario;
        this.stockDisponible = stockDisponible;
        this.activo = activo != null ? activo : Boolean.TRUE;
    }

    private void validarDatos(String sku, String nombre, BigDecimal precioUnitario, Integer stockDisponible) {
        if (sku == null || sku.isBlank()) {
            throw new ReglaNegocioException("El código SKU del producto es obligatorio.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new ReglaNegocioException("El nombre del producto es obligatorio.");
        }
        if (precioUnitario == null || precioUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ReglaNegocioException("El precio unitario debe ser mayor a cero.");
        }
        if (stockDisponible == null || stockDisponible < 0) {
            throw new ReglaNegocioException("El stock disponible no puede ser negativo.");
        }
    }

    public void descontarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new ReglaNegocioException("La cantidad a descontar debe ser mayor a cero.");
        }
        if (Boolean.FALSE.equals(this.activo)) {
            throw new ReglaNegocioException("El producto '" + this.nombre + "' no está activo en el catálogo.");
        }
        if (this.stockDisponible < cantidad) {
            throw new StockInsuficienteException(
                "Stock insuficiente para '" + this.nombre + "' (SKU: " + this.sku +
                "). Disponible: " + this.stockDisponible + ", solicitado: " + cantidad
            );
        }
        this.stockDisponible -= cantidad;
    }

    public void reponerStock(int cantidad) {
        if (cantidad <= 0) {
            throw new ReglaNegocioException("La cantidad a reponer debe ser mayor a cero.");
        }
        this.stockDisponible += cantidad;
    }

    public void actualizarInformacion(String nombre, String descripcion, BigDecimal precioUnitario,
                                      Integer stockDisponible, Boolean activo) {
        validarDatos(this.sku, nombre, precioUnitario, stockDisponible);
        this.nombre = nombre.trim();
        this.descripcion = descripcion != null ? descripcion.trim() : "";
        this.precioUnitario = precioUnitario;
        this.stockDisponible = stockDisponible;
        if (activo != null) {
            this.activo = activo;
        }
    }

    public Long getId() { return id; }
    public String getSku() { return sku; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public Integer getStockDisponible() { return stockDisponible; }
    public Boolean getActivo() { return activo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto producto)) return false;
        return Objects.equals(id, producto.id) && Objects.equals(sku, producto.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sku);
    }
}
