package com.yomy.pedidos.domain.model;

import com.yomy.pedidos.domain.exception.ReglaNegocioException;
import java.time.LocalDateTime;
import java.util.Objects;

public class Cliente {
    private Long id;
    private String documento;
    private String nombreCompleto;
    private String telefono;
    private String email;
    private String direccion;
    private LocalDateTime fechaRegistro;

    public Cliente(Long id, String documento, String nombreCompleto, String telefono,
                   String email, String direccion, LocalDateTime fechaRegistro) {
        validarDatos(documento, nombreCompleto, telefono);
        this.id = id;
        this.documento = documento.trim();
        this.nombreCompleto = nombreCompleto.trim();
        this.telefono = telefono.trim();
        this.email = email != null ? email.trim() : null;
        this.direccion = direccion != null ? direccion.trim() : null;
        this.fechaRegistro = fechaRegistro != null ? fechaRegistro : LocalDateTime.now();
    }

    private void validarDatos(String documento, String nombreCompleto, String telefono) {
        if (documento == null || documento.isBlank()) {
            throw new ReglaNegocioException("El documento del cliente es obligatorio.");
        }
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new ReglaNegocioException("El nombre completo del cliente es obligatorio.");
        }
        if (telefono == null || telefono.isBlank()) {
            throw new ReglaNegocioException("El teléfono del cliente es obligatorio.");
        }
    }

    public Long getId() { return id; }
    public String getDocumento() { return documento; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getDireccion() { return direccion; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente cliente)) return false;
        return Objects.equals(id, cliente.id) && Objects.equals(documento, cliente.documento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, documento);
    }
}
