package com.yomy.pedidos.infrastructure.in.web.controller;

import com.yomy.pedidos.application.port.in.GestionarProductoUseCase;
import com.yomy.pedidos.infrastructure.in.web.dto.ProductoRequest;
import com.yomy.pedidos.infrastructure.in.web.dto.ProductoResponse;
import com.yomy.pedidos.infrastructure.in.web.mapper.ApiMapper;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private final GestionarProductoUseCase gestionarProductoUseCase;
    private final ApiMapper mapper;

    public ProductoController(GestionarProductoUseCase gestionarProductoUseCase, ApiMapper mapper) {
        this.gestionarProductoUseCase = gestionarProductoUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(@Valid @RequestBody ProductoRequest request) {
        ProductoResponse response = mapper.toProductoResponse(
            gestionarProductoUseCase.crear(mapper.toProductoDomain(request))
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponse>> listar() {
        List<ProductoResponse> responses = gestionarProductoUseCase.listarTodos().stream()
                .map(mapper::toProductoResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toProductoResponse(gestionarProductoUseCase.obtenerPorId(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizar(@PathVariable Long id,
                                                       @Valid @RequestBody ProductoRequest request) {
        ProductoResponse response = mapper.toProductoResponse(
            gestionarProductoUseCase.actualizar(id, mapper.toProductoDomain(request))
        );
        return ResponseEntity.ok(response);
    }
}
