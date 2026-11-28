package com.yomy.pedidos.infrastructure.in.web.mapper;

import com.yomy.pedidos.application.port.in.CrearPedidoUseCase.CrearPedidoCommand;
import com.yomy.pedidos.application.port.in.CrearPedidoUseCase.ItemPedidoCommand;
import com.yomy.pedidos.domain.model.Cliente;
import com.yomy.pedidos.domain.model.DetallePedido;
import com.yomy.pedidos.domain.model.Pedido;
import com.yomy.pedidos.domain.model.Producto;
import com.yomy.pedidos.infrastructure.in.web.dto.ClienteRequest;
import com.yomy.pedidos.infrastructure.in.web.dto.ClienteResponse;
import com.yomy.pedidos.infrastructure.in.web.dto.DetallePedidoResponse;
import com.yomy.pedidos.infrastructure.in.web.dto.PedidoRequest;
import com.yomy.pedidos.infrastructure.in.web.dto.PedidoResponse;
import com.yomy.pedidos.infrastructure.in.web.dto.ProductoRequest;
import com.yomy.pedidos.infrastructure.in.web.dto.ProductoResponse;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ApiMapper {

    public Cliente toClienteDomain(ClienteRequest request) {
        return new Cliente(
            null,
            request.documento(),
            request.nombreCompleto(),
            request.telefono(),
            request.email(),
            request.direccion(),
            null
        );
    }

    public ClienteResponse toClienteResponse(Cliente domain) {
        return new ClienteResponse(
            domain.getId(),
            domain.getDocumento(),
            domain.getNombreCompleto(),
            domain.getTelefono(),
            domain.getEmail(),
            domain.getDireccion(),
            domain.getFechaRegistro()
        );
    }

    public Producto toProductoDomain(ProductoRequest request) {
        return new Producto(
            null,
            request.sku(),
            request.nombre(),
            request.descripcion(),
            request.precioUnitario(),
            request.stockDisponible(),
            request.activo()
        );
    }

    public ProductoResponse toProductoResponse(Producto domain) {
        return new ProductoResponse(
            domain.getId(),
            domain.getSku(),
            domain.getNombre(),
            domain.getDescripcion(),
            domain.getPrecioUnitario(),
            domain.getStockDisponible(),
            domain.getActivo()
        );
    }

    public CrearPedidoCommand toCrearPedidoCommand(PedidoRequest request) {
        List<ItemPedidoCommand> items = request.items().stream()
                .map(i -> new ItemPedidoCommand(i.productoId(), i.cantidad(), i.notaPersonalizacion()))
                .toList();
        return new CrearPedidoCommand(
            request.clienteId(),
            request.fechaEntregaEstimada(),
            items
        );
    }

    public PedidoResponse toPedidoResponse(Pedido domain) {
        List<DetallePedidoResponse> detalles = domain.getDetalles().stream()
                .map(this::toDetalleResponse)
                .toList();

        return new PedidoResponse(
            domain.getId(),
            domain.getCodigoPedido(),
            domain.getClienteId(),
            domain.getEstado(),
            domain.getTotal(),
            domain.getFechaCreacion(),
            domain.getFechaEntregaEstimada(),
            detalles
        );
    }

    private DetallePedidoResponse toDetalleResponse(DetallePedido det) {
        return new DetallePedidoResponse(
            det.getId(),
            det.getProductoId(),
            det.getNombreProducto(),
            det.getCantidad(),
            det.getPrecioUnitario(),
            det.getNotaPersonalizacion(),
            det.getSubtotal()
        );
    }
}
