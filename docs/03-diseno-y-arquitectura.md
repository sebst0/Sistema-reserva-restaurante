# Diagrama UML

# Arquitectura multicapa


# FoodControl – Sistema de Gestión de un Restaurante

## Estructura del proyecto

```text
FoodControl/
│
├── README.md
│
├── docs/
│   ├── 01-planeacion.md
│   ├── 02-requisitos-y-analisis.md
│   ├── 03-diseno-y-arquitectura.md
│   ├── 04-pruebas.md
│   ├── 05-mantenimiento.md
│   │
│   ├── uml/
│   │   ├── diagrama-clases.puml
│   │   └── diagrama-clases.png
│   │
│   └── evidencias/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   │
│   ├── model/
│   │   ├── Producto.java
│   │   ├── Plato.java
│   │   ├── Bebida.java
│   │   ├── Mesa.java
│   │   ├── Pedido.java
│   │   ├── DetallePedido.java
│   │   ├── Venta.java
│   │   ├── EstadoMesa.java
│   │   └── EstadoPedido.java
│   │
│   ├── repository/
│   │   ├── ProductoRepository.java
│   │   ├── MesaRepository.java
│   │   ├── PedidoRepository.java
│   │   └── VentaRepository.java
│   │
│   ├── service/
│   │   ├── ProductoService.java
│   │   ├── MesaService.java
│   │   ├── PedidoService.java
│   │   └── VentaService.java
│   │
│   └── view/
│       ├── MenuPrincipal.java
│       ├── ProductoView.java
│       ├── MesaView.java
│       ├── PedidoView.java
│       └── VentaView.java
│
└── .gitignore
```
