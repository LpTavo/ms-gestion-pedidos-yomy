package com.yomy.pedidos.infrastructure.in.web.controller;

import com.yomy.pedidos.application.port.in.RegistrarClienteUseCase;
import com.yomy.pedidos.infrastructure.in.web.dto.ClienteRequest;
import com.yomy.pedidos.infrastructure.in.web.dto.ClienteResponse;
import com.yomy.pedidos.infrastructure.in.web.mapper.ApiMapper;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final RegistrarClienteUseCase registrarClienteUseCase;
    private final ApiMapper mapper;

    public ClienteController(RegistrarClienteUseCase registrarClienteUseCase, ApiMapper mapper) {
        this.registrarClienteUseCase = registrarClienteUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> registrar(@Valid @RequestBody ClienteRequest request) {
        ClienteResponse response = mapper.toClienteResponse(
            registrarClienteUseCase.registrar(mapper.toClienteDomain(request))
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> listar() {
        List<ClienteResponse> responses = registrarClienteUseCase.listarTodos().stream()
                .map(mapper::toClienteResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toClienteResponse(registrarClienteUseCase.obtenerPorId(id)));
    }
}
