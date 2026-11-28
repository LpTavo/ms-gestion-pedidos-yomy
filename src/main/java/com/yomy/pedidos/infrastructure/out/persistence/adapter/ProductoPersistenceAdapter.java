package com.yomy.pedidos.infrastructure.out.persistence.adapter;

import com.yomy.pedidos.application.port.out.ProductoRepositoryPort;
import com.yomy.pedidos.domain.model.Producto;
import com.yomy.pedidos.infrastructure.out.persistence.mapper.PersistenceMapper;
import com.yomy.pedidos.infrastructure.out.persistence.repository.ProductoJpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class ProductoPersistenceAdapter implements ProductoRepositoryPort {

    private final ProductoJpaRepository productoJpaRepository;
    private final PersistenceMapper mapper;

    public ProductoPersistenceAdapter(ProductoJpaRepository productoJpaRepository, PersistenceMapper mapper) {
        this.productoJpaRepository = productoJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Producto guardar(Producto producto) {
        return mapper.toProductoDomain(productoJpaRepository.save(mapper.toProductoEntity(producto)));
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return productoJpaRepository.findById(id).map(mapper::toProductoDomain);
    }

    @Override
    public Optional<Producto> buscarPorSku(String sku) {
        return productoJpaRepository.findBySku(sku).map(mapper::toProductoDomain);
    }

    @Override
    public List<Producto> buscarTodos() {
        return productoJpaRepository.findAll().stream().map(mapper::toProductoDomain).toList();
    }
}
