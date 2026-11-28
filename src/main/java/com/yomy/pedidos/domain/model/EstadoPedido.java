package com.yomy.pedidos.domain.model;

public enum EstadoPedido {
    PENDIENTE,
    EN_PRODUCCION,
    LISTO,
    ENTREGADO,
    CANCELADO;

    public boolean puedeTransicionarA(EstadoPedido nuevoEstado) {
        if (this == nuevoEstado) {
            return true;
        }
        return switch (this) {
            case PENDIENTE -> nuevoEstado == EN_PRODUCCION || nuevoEstado == CANCELADO;
            case EN_PRODUCCION -> nuevoEstado == LISTO || nuevoEstado == CANCELADO;
            case LISTO -> nuevoEstado == ENTREGADO || nuevoEstado == CANCELADO;
            case ENTREGADO, CANCELADO -> false;
        };
    }
}
