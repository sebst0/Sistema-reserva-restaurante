# FoodControl — Sistema de gestión de restaurante

Aplicación de consola en Java que resuelve la gestión operativa de un restaurante:
productos del menú, mesas, pedidos y ventas. Proyecto académico desarrollado
aplicando el ciclo de vida del desarrollo de software (SDLC), programación
orientada a objetos y arquitectura multicapa.

> El repositorio se llama `Sistema-reserva-restaurante` por razones históricas.
> El nombre funcional del sistema es **FoodControl**.

## Contenido

| Sección | Documento |
| --- | --- |
| Planeación | [`docs/01-planeacion.md`](docs/01-planeacion.md) |
| Requisitos y análisis | [`docs/02-requisitos-y-analisis.md`](docs/02-requisitos-y-analisis.md) |
| Diseño, arquitectura y UML | [`docs/03-diseno-y-arquitectura.md`](docs/03-diseno-y-arquitectura.md) |
| Plan y resultados de pruebas | [`docs/04-pruebas.md`](docs/04-pruebas.md) |
| Mantenimiento y retrospectiva | [`docs/05-mantenimiento.md`](docs/05-mantenimiento.md) |
| Diagrama de clases (editable) | [`docs/uml/diagrama-clases.puml`](docs/uml/diagrama-clases.puml) |
| Diagrama de clases (imagen) | [`docs/uml/diagrama-clases.png`](docs/uml/diagrama-clases.png) |

## Requisitos

- JDK 17 o superior (el código también compila con JDK 8).
- No requiere dependencias externas ni base de datos.

## Cómo compilar

Desde la raíz del proyecto:

**Windows (PowerShell)**

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java | Select-Object -ExpandProperty FullName)
```

**Linux / macOS**

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
```

## Cómo ejecutar

```bash
java -cp out app.Main
```

Si aparece un error de versión de clase (`UnsupportedClassVersionError`), compilá
con el mismo JDK con el que vas a ejecutar, por ejemplo:

```bash
javac --release 17 -encoding UTF-8 -d out $(find src -name "*.java")
```

## Estructura del proyecto

```text
src/
├── app/            Punto de entrada y datos iniciales
│   ├── Main.java
│   └── DatosIniciales.java
├── view/           Interacción con el usuario
│   ├── MenuPrincipal.java
│   ├── Consola.java
│   ├── ProductoView.java
│   ├── MesaView.java
│   ├── PedidoView.java
│   └── VentaView.java
├── service/        Reglas de negocio y validaciones
│   ├── ProductoService.java
│   ├── MesaService.java
│   ├── PedidoService.java
│   └── VentaService.java
├── repository/     Almacenamiento y búsqueda de datos
│   ├── ProductoRepository.java
│   ├── MesaRepository.java
│   ├── PedidoRepository.java
│   └── VentaRepository.java
├── model/          Entidades del negocio
│   ├── Producto.java (abstracta)
│   ├── Plato.java
│   ├── Bebida.java
│   ├── Mesa.java
│   ├── Pedido.java
│   ├── DetallePedido.java
│   ├── Venta.java
│   ├── EstadoMesa.java (enum)
│   └── EstadoPedido.java (enum)
└── exception/
    └── NegocioException.java
```

Cada capa depende únicamente de la capa inferior: `view → service → repository → model`.
La clase `Main` solo construye las dependencias y arranca el menú.

## Cómo probar el flujo principal

El sistema arranca con **10 productos** (5 platos y 5 bebidas) y **5 mesas**
cargados desde `app/DatosIniciales.java`.

1. `2. Gestionar mesas` → `2. Reservar mesa` → mesa `1`, cliente `Ana`.
2. `3. Gestionar pedidos` → `1. Registrar pedido` → mesa `1`.
   Agregar producto `1` cantidad `2`, producto `6` cantidad `3`, y `0` para terminar.
3. `3. Actualizar estado de pedido` → pedido `1` → `3. Listo`.
4. `3. Actualizar estado de pedido` → pedido `1` → `4. Entregado`.
   La mesa vuelve a estar disponible y se genera la venta.
5. `4. Consultar ventas` → `1. Ver todas las ventas`.

El detalle de cada caso, con datos de entrada y resultado obtenido, está en
[`docs/04-pruebas.md`](docs/04-pruebas.md).

## Tecnologías

- Java (sin frameworks ni librerías externas).
- Git y GitHub para el control de versiones.
- PlantUML para el diagrama de clases.

## Limitaciones conocidas

- La información vive en memoria: al cerrar el programa se pierde.
- Interfaz de consola, sin interfaz gráfica.
- No incluye pagos electrónicos ni domicilios.

El resto de limitaciones, mejoras futuras y decisiones pendientes está en
[`docs/05-mantenimiento.md`](docs/05-mantenimiento.md).
