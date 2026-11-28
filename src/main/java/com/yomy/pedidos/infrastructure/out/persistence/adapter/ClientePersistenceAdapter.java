package com.yomy.pedidos.infrastructure.out.persistence.adapter;

import com.yomy.pedidos.application.port.out.ClienteRepositoryPort;
import com.yomy.pedidos.domain.model.Cliente;
import com.yomy.pedidos.infrastructure.out.persistence.mapper.PersistenceMapper;
import com.yomy.pedidos.infrastructure.out.persistence.repository.ClienteJpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class ClientePersistenceAdapter implements ClienteRepositoryPort {

    private final ClienteJpaRepository clienteJpaRepository;
    private final PersistenceMapper mapper;

    public ClientePersistenceAdapter(ClienteJpaRepository clienteJpaRepository, PersistenceMapper mapper) {
        this.clienteJpaRepository = clienteJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return mapper.toClienteDomain(clienteJpaRepository.save(mapper.toClienteEntity(cliente)));
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteJpaRepository.findById(id).map(mapper::toClienteDomain);
    }

    @Override
    public Optional<Cliente> buscarPorDocumento(String documento) {
        return clienteJpaRepository.findByDocumento(documento).map(mapper::toClienteDomain);
    }

    @Override
    public List<Cliente> buscarTodos() {
        return clienteJpaRepository.findAll().stream().map(mapper::toClienteDomain).toList();
    }
}
