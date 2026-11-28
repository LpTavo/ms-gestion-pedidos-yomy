package com.yomy.pedidos.application.port.in;

import com.yomy.pedidos.domain.model.Cliente;
import java.util.List;

public interface RegistrarClienteUseCase {
    Cliente registrar(Cliente cliente);
    Cliente obtenerPorId(Long id);
    List<Cliente> listarTodos();
}
