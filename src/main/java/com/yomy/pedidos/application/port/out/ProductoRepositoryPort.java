package com.yomy.pedidos.application.port.out;

import com.yomy.pedidos.domain.model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoRepositoryPort {
    Producto guardar(Producto producto);
    Optional<Producto> buscarPorId(Long id);
    Optional<Producto> buscarPorSku(String sku);
    List<Producto> buscarTodos();
}
