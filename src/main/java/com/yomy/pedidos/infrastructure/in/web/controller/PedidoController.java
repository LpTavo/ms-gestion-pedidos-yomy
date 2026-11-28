package com.yomy.pedidos.infrastructure.in.web.controller;

import com.yomy.pedidos.application.port.in.ActualizarEstadoPedidoUseCase;
import com.yomy.pedidos.application.port.in.ConsultarPedidoUseCase;
import com.yomy.pedidos.application.port.in.CrearPedidoUseCase;
import com.yomy.pedidos.domain.model.EstadoPedido;
import com.yomy.pedidos.infrastructure.in.web.dto.ActualizarEstadoPedidoRequest;
import com.yomy.pedidos.infrastructure.in.web.dto.PedidoRequest;
import com.yomy.pedidos.infrastructure.in.web.dto.PedidoResponse;
import com.yomy.pedidos.infrastructure.in.web.mapper.ApiMapper;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoController {

    private final CrearPedidoUseCase crearPedidoUseCase;
    private final ActualizarEstadoPedidoUseCase actualizarEstadoPedidoUseCase;
    private final ConsultarPedidoUseCase consultarPedidoUseCase;
    private final ApiMapper mapper;

    public PedidoController(CrearPedidoUseCase crearPedidoUseCase,
                            ActualizarEstadoPedidoUseCase actualizarEstadoPedidoUseCase,
                            ConsultarPedidoUseCase consultarPedidoUseCase,
                            ApiMapper mapper) {
        this.crearPedidoUseCase = crearPedidoUseCase;
        this.actualizarEstadoPedidoUseCase = actualizarEstadoPedidoUseCase;
        this.consultarPedidoUseCase = consultarPedidoUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> crear(@Valid @RequestBody PedidoRequest request) {
        PedidoResponse response = mapper.toPedidoResponse(
            crearPedidoUseCase.crearPedido(mapper.toCrearPedidoCommand(request))
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listar(
            @RequestParam(required = false) EstadoPedido estado,
            @RequestParam(required = false) Long clienteId) {
        List<PedidoResponse> responses = consultarPedidoUseCase.listarPedidos(estado, clienteId).stream()
                .map(mapper::toPedidoResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toPedidoResponse(consultarPedidoUseCase.obtenerPorId(id)));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoResponse> actualizarEstado(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarEstadoPedidoRequest request) {
        PedidoResponse response = mapper.toPedidoResponse(
            actualizarEstadoPedidoUseCase.actualizarEstado(id, request.estado())
        );
        return ResponseEntity.ok(response);
    }
}
