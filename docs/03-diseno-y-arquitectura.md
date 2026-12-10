# 3. Diseño del sistema

## 3.1. Arquitectura multicapa

La solución se organiza en cinco responsabilidades con dependencias en un solo
sentido: `app → view → service → repository → model`. Ninguna capa conoce a la capa
superior.

| Capa | Paquete | Responsabilidad | Clases |
| --- | --- | --- | --- |
| Entrada | `app` | Crear las dependencias, cargar datos iniciales y arrancar la aplicación | `Main`, `DatosIniciales` |
| Presentación | `view` | Leer datos del usuario, mostrar resultados y capturar los errores de negocio | `MenuPrincipal`, `Consola`, `ProductoView`, `MesaView`, `PedidoView`, `VentaView` |
| Negocio | `service` | Aplicar las reglas del restaurante, validar y coordinar los repositorios | `ProductoService`, `MesaService`, `PedidoService`, `VentaService` |
| Datos | `repository` | Guardar, buscar, actualizar y eliminar objetos en memoria | `ProductoRepository`, `MesaRepository`, `PedidoRepository`, `VentaRepository` |
| Dominio | `model` | Representar las entidades y el comportamiento propio de cada una | `Producto`, `Plato`, `Bebida`, `Mesa`, `Pedido`, `DetallePedido`, `Venta`, `EstadoMesa`, `EstadoPedido` |
| Soporte | `exception` | Comunicar errores controlados entre capas | `NegocioException` |

### Reglas de dependencia aplicadas

- `Main` no contiene reglas de negocio ni `Scanner`: solo instancia repositorios,
  servicios, vistas y arranca `MenuPrincipal`.
- Las vistas no crean objetos del modelo. Por ejemplo, `ProductoView` no ejecuta
  `new Plato(...)`; le pasa los datos a `ProductoService.registrarPlato(...)`.
- Los servicios son los únicos que lanzan `NegocioException`. Las vistas la capturan
  y muestran el mensaje al usuario.
- Los repositorios no validan reglas de negocio, solo almacenan y buscan.
- El modelo no imprime por consola: devuelve `String` mediante `describir()` y la
  vista decide cómo mostrarlo.

## 3.2. Estructura del proyecto

```text
FoodControl/
├── README.md
├── docs/
│   ├── 01-planeacion.md
│   ├── 02-requisitos-y-analisis.md
│   ├── 03-diseno-y-arquitectura.md
│   ├── 04-pruebas.md
│   ├── 05-mantenimiento.md
│   └── uml/
│       ├── diagrama-clases.puml     (fuente editable)
│       ├── diagrama-clases.png      (imagen)
│       └── diagrama-clases.svg      (imagen vectorial)
├── src/
│   ├── app/
│   ├── view/
│   ├── service/
│   ├── repository/
│   ├── model/
│   └── exception/
└── .gitignore
```

## 3.3. Diagrama UML de clases

![Diagrama de clases](uml/diagrama-clases.png)

- Fuente editable: [`uml/diagrama-clases.puml`](uml/diagrama-clases.puml)
- Imagen vectorial: [`uml/diagrama-clases.svg`](uml/diagrama-clases.svg)

### Herencia

`Producto` es una clase **abstracta** con el atributo `precio`, `existencia` y los
métodos comunes `calcularSubtotal(int)` y `describir()`. De ella heredan:

- `Plato`, que agrega `esColombiano`.
- `Bebida`, que agrega `mililitros`.

Ambas subclases **sobrescriben** `getCategoria()` y `describir()`. El polimorfismo se
usa en `ProductoView`, que recorre una `List<Producto>` y llama `describir()` sin
conocer el tipo concreto, y en `ProductoService`, que filtra por `getCategoria()`.

### Relaciones principales y multiplicidades

| Relación | Multiplicidad | Tipo |
| --- | --- | --- |
| `Plato`, `Bebida` → `Producto` | — | Generalización (herencia) |
| `Pedido` → `DetallePedido` | `1` a `1..*` | Composición |
| `DetallePedido` → `Producto` | `0..*` a `1` | Asociación |
| `Pedido` → `Mesa` | `0..*` a `1` | Asociación |
| `Venta` → `Pedido` | `0..1` a `1` | Asociación |
| `Mesa` → `EstadoMesa` | `1` a `1` | Asociación |
| `Pedido` → `EstadoPedido` | `1` a `1` | Asociación |
| `*Repository` → entidad del modelo | `1` a `0..*` | Agregación |
| `MenuPrincipal` → vistas | `1` a `1` | Composición |
| `*Service` → `*Repository` | `1` a `1` | Dependencia |
| `*View` → `*Service` | `1` a `1` | Dependencia |

## 3.4. Decisiones de diseño

| Decisión | Motivo |
| --- | --- |
| `Producto` abstracta | Evita instanciar un producto sin categoría y obliga a `Plato` y `Bebida` a definir `getCategoria()`. |
| `EstadoMesa` y `EstadoPedido` como `enum` | Reemplazan las cadenas `"PENDIENTE"`, `"LISTO"`, etc. Evitan errores de tipeo y permiten comparar estados con `ordinal()` y `esFinal()`. |
| `NegocioException` como excepción *checked* | Obliga a la vista a manejar el error; no se puede ignorar silenciosamente. |
| Repositorios que devuelven listas no modificables | Protegen el estado interno: la vista no puede alterar la colección por fuera del servicio. |
| Códigos correlativos en los repositorios (`siguienteCodigo()`) | Centraliza la generación de identificadores y evita que la vista los invente. |
| Venta generada por `PedidoService` al entregar | Garantiza la regla RN-06: solo los pedidos entregados se convierten en ventas. |
| `Consola` compartida | Evita repetir el manejo de `Scanner`, `NumberFormatException` y mensajes de validación en cada vista. |

## 3.5. Trazabilidad requisito → diseño → prueba

| Requisito | Clases relacionadas | Casos de prueba |
| --- | --- | --- |
| RF-01 Gestión de productos | `ProductoView`, `ProductoService`, `ProductoRepository`, `Producto` | CP-05, CP-06 |
| RF-02 Clasificación de productos | `Producto`, `Plato`, `Bebida`, `ProductoService.listarPorCategoria` | CP-01 |
| RF-03 Gestión de mesas | `MesaView`, `MesaService`, `MesaRepository`, `Mesa` | CP-09 |
| RF-04 Gestión de pedidos | `PedidoView`, `PedidoService`, `Pedido`, `DetallePedido` | CP-01 |
| RF-05 Administración de pedidos | `PedidoService.cambiarEstado`, `PedidoService.cancelar` | CP-04, CP-07 |
| RF-06 Cálculo de pedidos | `DetallePedido.calcularSubtotal`, `Pedido.calcularTotal` | CP-01, CP-03 |
| RF-07 Consulta de ventas | `VentaView`, `VentaService`, `VentaRepository`, `Venta` | CP-01 |

## 3.6. Reglas de negocio implementadas en código

| Regla | Dónde se aplica |
| --- | --- |
| RN-01 Código de producto único | `ProductoService.registrarPlato` / `registrarBebida` |
| RN-02 Mesa disponible u ocupada | `MesaService.reservar` / `liberar` |
| RN-03 Pedido con mesa y al menos un producto | `PedidoService.iniciarPedido` y `confirmarPedido` |
| RN-04 No cancelar pedidos finalizados | `PedidoService.cancelar` |
| RN-05 Subtotal y total | `DetallePedido.calcularSubtotal`, `Pedido.calcularTotal` |
| RN-06 Solo los pedidos entregados son ventas | `PedidoService.cambiarEstado` |
| RN-07 Máximo 8 mesas | `MesaService.registrar` |
| RN-08 Las existencias no se descuentan dos veces | `PedidoService.confirmarPedido` (descuenta una sola vez, al confirmar) |
| RN-09 Un pedido no retrocede de estado | `PedidoService.cambiarEstado` (compara `ordinal()`) |

## 3.7. Diagrama de casos de uso

Los actores son **Administrador** y **Mesero**. Ambos acceden al menú principal; el
administrador usa productos y ventas, el mesero usa mesas y pedidos.

```text
                 +----------------------------------+
                 |            FoodControl           |
   Administrador | (Gestionar productos)            |
        o------->| (Consultar ventas)               |
                 | (Gestionar mesas)                |
      Mesero o-->| (Registrar pedido)               |
                 | (Actualizar estado de pedido)     |
                 | (Cancelar pedido)                |
                 +----------------------------------+
```
