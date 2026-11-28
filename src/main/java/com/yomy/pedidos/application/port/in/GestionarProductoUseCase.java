package com.yomy.pedidos.application.port.in;

import com.yomy.pedidos.domain.model.Producto;
import java.util.List;

public interface GestionarProductoUseCase {
    Producto crear(Producto producto);
    Producto actualizar(Long id, Producto productoActualizado);
    Producto obtenerPorId(Long id);
    List<Producto> listarTodos();
}
