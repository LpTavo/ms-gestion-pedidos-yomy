package com.yomy.pedidos.application.service;

import com.yomy.pedidos.application.port.in.ActualizarEstadoPedidoUseCase;
import com.yomy.pedidos.application.port.in.ConsultarPedidoUseCase;
import com.yomy.pedidos.application.port.in.CrearPedidoUseCase;
import com.yomy.pedidos.application.port.out.ClienteRepositoryPort;
import com.yomy.pedidos.application.port.out.PedidoRepositoryPort;
import com.yomy.pedidos.application.port.out.ProductoRepositoryPort;
import com.yomy.pedidos.domain.exception.RecursoNoEncontradoException;
import com.yomy.pedidos.domain.exception.ReglaNegocioException;
import com.yomy.pedidos.domain.model.DetallePedido;
import com.yomy.pedidos.domain.model.EstadoPedido;
import com.yomy.pedidos.domain.model.Pedido;
import com.yomy.pedidos.domain.model.Producto;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PedidoService implements CrearPedidoUseCase, ActualizarEstadoPedidoUseCase, ConsultarPedidoUseCase {

    private final PedidoRepositoryPort pedidoRepositoryPort;
    private final ClienteRepositoryPort clienteRepositoryPort;
    private final ProductoRepositoryPort productoRepositoryPort;

    public PedidoService(PedidoRepositoryPort pedidoRepositoryPort,
                        ClienteRepositoryPort clienteRepositoryPort,
                        ProductoRepositoryPort productoRepositoryPort) {
        this.pedidoRepositoryPort = pedidoRepositoryPort;
        this.clienteRepositoryPort = clienteRepositoryPort;
        this.productoRepositoryPort = productoRepositoryPort;
    }

    @Override
    public Pedido crearPedido(CrearPedidoCommand command) {
        if (command == null || command.items() == null || command.items().isEmpty()) {
            throw new ReglaNegocioException("El pedido debe incluir al menos un ítem.");
        }

        clienteRepositoryPort.buscarPorId(command.clienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                    "Cliente no encontrado con ID: " + command.clienteId()
                ));

        List<DetallePedido> detalles = new ArrayList<>();

        for (ItemPedidoCommand item : command.items()) {
            Producto producto = productoRepositoryPort.buscarPorId(item.productoId())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Producto no encontrado con ID: " + item.productoId()
                    ));

            producto.descontarStock(item.cantidad());
            productoRepositoryPort.guardar(producto);

            DetallePedido detalle = new DetallePedido(
                null,
                producto.getId(),
                producto.getNombre(),
                item.cantidad(),
                producto.getPrecioUnitario(),
                item.notaPersonalizacion()
            );
            detalles.add(detalle);
        }

        Pedido pedido = new Pedido(
            null,
            null,
            command.clienteId(),
            EstadoPedido.PENDIENTE,
            null,
            command.fechaEntregaEstimada(),
            detalles
        );

        return pedidoRepositoryPort.guardar(pedido);
    }

    @Override
    public Pedido actualizarEstado(Long pedidoId, EstadoPedido nuevoEstado) {
        Pedido pedido = obtenerPorId(pedidoId);
        EstadoPedido estadoAnterior = pedido.getEstado();

        pedido.cambiarEstado(nuevoEstado);

        if (nuevoEstado == EstadoPedido.CANCELADO && estadoAnterior != EstadoPedido.CANCELADO) {
            for (DetallePedido detalle : pedido.getDetalles()) {
                Producto producto = productoRepositoryPort.buscarPorId(detalle.getProductoId())
                        .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Producto no encontrado con ID: " + detalle.getProductoId()
                        ));
                producto.reponerStock(detalle.getCantidad());
                productoRepositoryPort.guardar(producto);
            }
        }

        return pedidoRepositoryPort.guardar(pedido);
    }

    @Override
    @Transactional(readOnly = true)
    public Pedido obtenerPorId(Long id) {
        return pedidoRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Pedido no encontrado con ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pedido> listarPedidos(EstadoPedido estado, Long clienteId) {
        return pedidoRepositoryPort.buscarConFiltros(estado, clienteId);
    }
}
