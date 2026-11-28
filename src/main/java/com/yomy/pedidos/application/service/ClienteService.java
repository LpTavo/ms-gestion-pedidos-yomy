package com.yomy.pedidos.application.service;

import com.yomy.pedidos.application.port.in.RegistrarClienteUseCase;
import com.yomy.pedidos.application.port.out.ClienteRepositoryPort;
import com.yomy.pedidos.domain.exception.RecursoNoEncontradoException;
import com.yomy.pedidos.domain.exception.ReglaNegocioException;
import com.yomy.pedidos.domain.model.Cliente;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClienteService implements RegistrarClienteUseCase {

    private final ClienteRepositoryPort clienteRepositoryPort;

    public ClienteService(ClienteRepositoryPort clienteRepositoryPort) {
        this.clienteRepositoryPort = clienteRepositoryPort;
    }

    @Override
    public Cliente registrar(Cliente cliente) {
        clienteRepositoryPort.buscarPorDocumento(cliente.getDocumento())
                .ifPresent(existing -> {
                    throw new ReglaNegocioException(
                        "Ya existe un cliente registrado con el documento: " + cliente.getDocumento()
                    );
                });
        return clienteRepositoryPort.guardar(cliente);
    }

    @Override
    @Transactional(readOnly = true)
    public Cliente obtenerPorId(Long id) {
        return clienteRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> listarTodos() {
        return clienteRepositoryPort.buscarTodos();
    }
}
