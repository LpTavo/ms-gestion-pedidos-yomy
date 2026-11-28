package com.yomy.pedidos.infrastructure.out.persistence.mapper;

import com.yomy.pedidos.domain.model.Cliente;
import com.yomy.pedidos.domain.model.DetallePedido;
import com.yomy.pedidos.domain.model.Pedido;
import com.yomy.pedidos.domain.model.Producto;
import com.yomy.pedidos.infrastructure.out.persistence.entity.ClienteEntity;
import com.yomy.pedidos.infrastructure.out.persistence.entity.DetallePedidoEntity;
import com.yomy.pedidos.infrastructure.out.persistence.entity.PedidoEntity;
import com.yomy.pedidos.infrastructure.out.persistence.entity.ProductoEntity;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class PersistenceMapper {

    public ClienteEntity toClienteEntity(Cliente domain) {
        ClienteEntity entity = new ClienteEntity();
        entity.setId(domain.getId());
        entity.setDocumento(domain.getDocumento());
        entity.setNombreCompleto(domain.getNombreCompleto());
        entity.setTelefono(domain.getTelefono());
        entity.setEmail(domain.getEmail());
        entity.setDireccion(domain.getDireccion());
        entity.setFechaRegistro(domain.getFechaRegistro());
        return entity;
    }

    public Cliente toClienteDomain(ClienteEntity entity) {
        return new Cliente(
            entity.getId(),
            entity.getDocumento(),
            entity.getNombreCompleto(),
            entity.getTelefono(),
            entity.getEmail(),
            entity.getDireccion(),
            entity.getFechaRegistro()
        );
    }

    public ProductoEntity toProductoEntity(Producto domain) {
        ProductoEntity entity = new ProductoEntity();
        entity.setId(domain.getId());
        entity.setSku(domain.getSku());
        entity.setNombre(domain.getNombre());
        entity.setDescripcion(domain.getDescripcion());
        entity.setPrecioUnitario(domain.getPrecioUnitario());
        entity.setStockDisponible(domain.getStockDisponible());
        entity.setActivo(domain.getActivo());
        return entity;
    }

    public Producto toProductoDomain(ProductoEntity entity) {
        return new Producto(
            entity.getId(),
            entity.getSku(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getPrecioUnitario(),
            entity.getStockDisponible(),
            entity.getActivo()
        );
    }

    public PedidoEntity toPedidoEntity(Pedido domain) {
        PedidoEntity entity = new PedidoEntity();
        entity.setId(domain.getId());
        entity.setCodigoPedido(domain.getCodigoPedido());
        entity.setClienteId(domain.getClienteId());
        entity.setEstado(domain.getEstado());
        entity.setTotal(domain.getTotal());
        entity.setFechaCreacion(domain.getFechaCreacion());
        entity.setFechaEntregaEstimada(domain.getFechaEntregaEstimada());

        for (DetallePedido det : domain.getDetalles()) {
            DetallePedidoEntity detEntity = new DetallePedidoEntity();
            detEntity.setId(det.getId());
            detEntity.setProductoId(det.getProductoId());
            detEntity.setNombreProducto(det.getNombreProducto());
            detEntity.setCantidad(det.getCantidad());
            detEntity.setPrecioUnitario(det.getPrecioUnitario());
            detEntity.setNotaPersonalizacion(det.getNotaPersonalizacion());
            detEntity.setSubtotal(det.getSubtotal());
            entity.addDetalle(detEntity);
        }

        return entity;
    }

    public Pedido toPedidoDomain(PedidoEntity entity) {
        List<DetallePedido> detalles = entity.getDetalles().stream()
                .map(d -> new DetallePedido(
                    d.getId(),
                    d.getProductoId(),
                    d.getNombreProducto(),
                    d.getCantidad(),
                    d.getPrecioUnitario(),
                    d.getNotaPersonalizacion()
                ))
                .toList();

        return new Pedido(
            entity.getId(),
            entity.getCodigoPedido(),
            entity.getClienteId(),
            entity.getEstado(),
            entity.getFechaCreacion(),
            entity.getFechaEntregaEstimada(),
            detalles
        );
    }
}
