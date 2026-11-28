package com.yomy.pedidos.application.service;

import com.yomy.pedidos.application.port.in.GestionarProductoUseCase;
import com.yomy.pedidos.application.port.out.ProductoRepositoryPort;
import com.yomy.pedidos.domain.exception.RecursoNoEncontradoException;
import com.yomy.pedidos.domain.exception.ReglaNegocioException;
import com.yomy.pedidos.domain.model.Producto;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductoService implements GestionarProductoUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public ProductoService(ProductoRepositoryPort productoRepositoryPort) {
        this.productoRepositoryPort = productoRepositoryPort;
    }

    @Override
    public Producto crear(Producto producto) {
        productoRepositoryPort.buscarPorSku(producto.getSku())
                .ifPresent(existing -> {
                    throw new ReglaNegocioException(
                        "Ya existe un producto registrado con el SKU: " + producto.getSku()
                    );
                });
        return productoRepositoryPort.guardar(producto);
    }

    @Override
    public Producto actualizar(Long id, Producto productoActualizado) {
        Producto actual = obtenerPorId(id);
        actual.actualizarInformacion(
            productoActualizado.getNombre(),
            productoActualizado.getDescripcion(),
            productoActualizado.getPrecioUnitario(),
            productoActualizado.getStockDisponible(),
            productoActualizado.getActivo()
        );
        return productoRepositoryPort.guardar(actual);
    }

    @Override
    @Transactional(readOnly = true)
    public Producto obtenerPorId(Long id) {
        return productoRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listarTodos() {
        return productoRepositoryPort.buscarTodos();
    }
}
