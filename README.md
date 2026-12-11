# FoodControl — Sistema de gestión de restaurante

Aplicación de consola en Java que resuelve la gestión operativa de un restaurante:
productos del menú, mesas, pedidos y ventas. Proyecto académico desarrollado
aplicando el ciclo de vida del desarrollo de software (SDLC), programación
orientada a objetos y arquitectura multicapa.

> El repositorio se llama `Sistema-reserva-restaurante` por razones históricas.
> El nombre funcional del sistema es **FoodControl**.

## Problema identificado

Un restaurante pequeño lleva su operación en papel: la lista de mesas, los
pedidos de cada mesa y el valor de lo vendido. Esto genera tres problemas
concretos:

- No hay certeza de qué mesas están ocupadas y cuáles disponibles, por lo que se
  asignan mesas ya usadas.
- Los pedidos se pierden o se mezclan entre mesas, y los productos del menú no
  tienen un precio único confiable, así que el total se calcula mal.
- Al cerrar el día no existe un registro de ventas que permita saber cuánto se
  recaudó.

## Solución propuesta

FoodControl modela la operación como una cadena de cuatro entidades:

```
Producto (el menú) → Mesa (dónde se atiende) → Pedido (qué se pidió) → Venta (cuánto se cobró)
```

El sistema impide vender sin pedido, pedir en una mesa que no está ocupada y
pedir un producto que no exista en el menú. Cuando un pedido se marca como
entregado, el sistema libera la mesa y registra automáticamente la venta con su
valor total.

## Integrantes y responsabilidades

- **Juan Sebastián Cabarca Navarro** — [`sebst0`](https://github.com/sebst0)
  - cod: 0192821
  - Coordinación, levantamiento de requisitos, diseño UML y arquitectura, desarrollo del modelo, lógica de negocio, presentación, pruebas y documentación.

- **Santiago Sánchez Gómez** — [`san16carpin11-svg`](https://github.com/san16carpin11-svg)
  - cod: 0192834
  - Diagrama de casos de uso y revisión de la documentación del SDLC.

El detalle de roles por actividad está en
[`docs/01-planeacion.md`](docs/01-planeacion.md#7-integrantes-y-responsabilidades).

## Funcionalidades principales

| Código | Funcionalidad |
| --- | --- |
| RF-01 | Gestión de productos: registrar, consultar, actualizar y eliminar productos del menú. |
| RF-02 | Clasificación de productos en platos y bebidas. |
| RF-03 | Gestión de mesas: consultar, reservar, liberar y registrar mesas (máximo 8). |
| RF-04 | Gestión de pedidos: crear un pedido sobre una mesa ocupada y agregarle productos con cantidad. |
| RF-05 | Administración de pedidos: consultar, cambiar de estado y cancelar pedidos no finalizados. |
| RF-06 | Cálculo automático de subtotales por producto y total por pedido. |
| RF-07 | Consulta de ventas generadas por los pedidos entregados y total acumulado. |

La especificación completa, con prioridad y criterios de aceptación, está en
[`docs/02-requisitos-y-analisis.md`](docs/02-requisitos-y-analisis.md).

## Arquitectura utilizada

Arquitectura multicapa con dependencias en un solo sentido:

```
view → service → repository → model
                    ↑
                exception (transversal)
```

| Capa | Paquete | Responsabilidad |
| --- | --- | --- |
| Presentación | `view` | Captura de datos y mensajes por consola. No aplica reglas. |
| Negocio | `service` | Validaciones y reglas del restaurante. |
| Datos | `repository` | Almacenamiento y búsqueda en memoria. |
| Modelo | `model` | Entidades del dominio. |
| Arranque | `app` | Construye las dependencias y arranca el menú. |
| Errores | `exception` | `NegocioException`, el error de negocio del sistema. |

La clase `Main` solo construye las dependencias y arranca el menú: no contiene
reglas, validaciones ni cálculos. El diseño detallado, con las decisiones y la
trazabilidad requisito → clase → prueba, está en
[`docs/03-diseno-y-arquitectura.md`](docs/03-diseno-y-arquitectura.md).

## Tecnologías

- Java (sin frameworks ni dependencias externas).
- Compatible con **Java 8** en adelante (probado compilando con `--release 8`).
- Git y GitHub para el control de versiones.
- PlantUML para el diagrama de clases.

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
docs/               Documentación del SDLC y diagramas
```

## Cómo compilar y ejecutar

Requisito: un JDK instalado (`javac` y `java`). No requiere base de datos ni
dependencias externas.

### Windows (PowerShell)

```powershell
javac --release 8 -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java | Select-Object -ExpandProperty FullName)
java -cp out app.Main
```

### Linux / macOS

```bash
javac --release 8 -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out app.Main
```

> **Si `javac` es Java 8**, la opción `--release` no existe (apareció en Java 9).
> En ese caso compilá sin ella: `javac -encoding UTF-8 -d out ...`
>
> **Si aparece `UnsupportedClassVersionError`**, significa que compilaste con un
> JDK más nuevo que el `java` que ejecuta. Compilá con `--release 8` y ejecutá con
> el mismo JDK, o usá `java -cp out app.Main` después de ajustar el `JAVA_HOME`.

## Ejemplo de uso

El sistema arranca con **10 productos** (5 platos y 5 bebidas) y **5 mesas**
cargados desde `app/DatosIniciales.java`.

1. `2. Gestionar mesas` → `2. Reservar mesa` → mesa `1`, cliente `Ana`.
2. `3. Gestionar pedidos` → `1. Registrar pedido` → mesa `1`.
   Agregar producto `1` cantidad `2`, producto `6` cantidad `3`, y `0` para terminar.
3. `3. Actualizar estado de pedido` → pedido `1` → `3. Listo`.
4. `3. Actualizar estado de pedido` → pedido `1` → `4. Entregado`.
   La mesa vuelve a estar disponible y se genera la venta.
5. `4. Consultar ventas` → `1. Ver todas las ventas`.

Salida esperada para el pedido:

```text
Pedido: 1
Mesa: 1 | Cliente: Ana
Estado: Pendiente
Productos:
  2x Bandeja paisa = $56000
  3x Limonada = $15000
TOTAL: $71000
```

El detalle de cada caso, con datos de entrada y resultado obtenido, está en
[`docs/04-pruebas.md`](docs/04-pruebas.md).

## Diagrama UML de clases

- Editable: [`docs/uml/diagrama-clases.puml`](docs/uml/diagrama-clases.puml)
- Imagen: [`docs/uml/diagrama-clases.png`](docs/uml/diagrama-clases.png)
- Vector: [`docs/uml/diagrama-clases.svg`](docs/uml/diagrama-clases.svg)

El diagrama incluye las 26 clases del sistema, con atributos tipados, métodos,
visibilidad, herencia de `Producto` hacia `Plato` y `Bebida`, asociaciones y
multiplicidades, y la capa a la que pertenece cada clase.

## Estado actual del proyecto

Versión funcional y entregable:

- Compila sin errores ni advertencias con `-Xlint:all` y con `--release 8`.
- Cubre los 7 requisitos funcionales y los 6 no funcionales definidos.
- 10 casos de prueba documentados y aprobados, más 5 validaciones adicionales.
- Sin pruebas unitarias automatizadas: la verificación es funcional de caja negra
  sobre la consola, con evidencia registrada en `docs/04-pruebas.md`.

## Limitaciones y mejoras futuras

- **Persistencia:** la información vive en memoria y se pierde al cerrar el
  programa.
- **Interfaz:** solo consola, sin interfaz gráfica.
- **Pagos y domicilios:** fuera del alcance de esta versión.

Las mejoras futuras (persistencia en archivos o base de datos, interfaz gráfica,
reportes, control de inventario de ingredientes y pruebas unitarias con JUnit)
están detalladas en [`docs/05-mantenimiento.md`](docs/05-mantenimiento.md).

## Fuentes y recursos consultados

- Documentación oficial de Java SE — `Scanner`, colecciones, `try/catch` y
  excepciones: <https://docs.oracle.com/en/java/javase/>
- Guía de referencia de PlantUML para diagramas de clases:
  <https://plantuml.com/class-diagram>
- Documentación de Git: <https://git-scm.com/doc>
- readme.so, como apoyo para organizar este archivo: <https://readme.so>
- Material y apuntes del curso de Programación Orientada a Objetos.
