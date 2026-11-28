# ms-gestion-pedidos-yomy

Microservicio REST desarrollado con **Spring Boot 3.3.5** y **Java 17** bajo **Arquitectura Hexagonal** para la gestión de clientes, productos artesanales y pedidos de **Accesorios Yomy Manos Creativas**.

## Arquitectura y Stack

* **Lenguaje y Framework:** Java 17, Spring Boot 3.3.5 (Spring Web, Spring Data JPA, Bean Validation)
* **Arquitectura:** Hexagonal (`domain`, `application`, `infrastructure`)
* **Persistencia:** PostgreSQL (alojada en Render)
* **Contenedor y Despliegue:** Docker + Maven en Render
* **URL Base Desplegada:** `https://ms-gestion-pedidos-yomy.onrender.com/api/v1/`

## Endpoints Principales

### Clientes (`/api/v1/clientes`)
* `POST /api/v1/clientes` — Registrar un cliente.
* `GET /api/v1/clientes` — Listar clientes.
* `GET /api/v1/clientes/{id}` — Consultar cliente por ID.

### Productos (`/api/v1/productos`)
* `POST /api/v1/productos` — Crear producto artesanal.
* `GET /api/v1/productos` — Listar productos.
* `GET /api/v1/productos/{id}` — Consultar producto por ID.
* `PUT /api/v1/productos/{id}` — Actualizar producto.

### Pedidos (`/api/v1/pedidos`)
* `POST /api/v1/pedidos` — Crear pedido, calcular total y descontar stock.
* `GET /api/v1/pedidos` — Listar pedidos (soporta filtros opcionales `estado` y `clienteId`).
* `GET /api/v1/pedidos/{id}` — Consultar pedido por ID.
* `PATCH /api/v1/pedidos/{id}/estado` — Actualizar estado del pedido (reponiendo stock si pasa a `CANCELADO`).

## Flujo de Ramas

* `main`: Rama principal con el código estable y desplegado en Render.
* `develop`: Rama de desarrollo e integración de cambios.
