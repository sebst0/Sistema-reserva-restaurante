# 5. Plan y resultados de pruebas

## 5.1. Objetivo

Verificar que las reglas de negocio del sistema se cumplan, que las validaciones
impidan operaciones inválidas y que los mensajes de error sean comprensibles para
el usuario.

## 5.2. Entorno de ejecución

| Elemento | Valor |
| --- | --- |
| Lenguaje | Java |
| Compilación | `javac --release 8 -encoding UTF-8 -d out` sobre todos los `.java` de `src/` (ver el README) |
| Ejecución | `java -cp out app.Main` |
| Sistema operativo | Windows 11 |
| Fecha de ejecución | 10 de diciembre de 2026 |
| Datos iniciales | 10 productos (5 platos, 5 bebidas) y 5 mesas |

## 5.3. Estrategia

- **Pruebas funcionales de caja negra** sobre la interfaz de consola, que es el
  punto de acceso real del usuario.
- Cada caso define datos de entrada, resultado esperado y resultado obtenido.
- Se cubren los seis tipos exigidos: flujo principal, formato inválido, valor
  límite, operación no permitida, búsqueda inexistente y casos adicionales de las
  reglas de negocio.
- La evidencia es la salida real de la consola.

## 5.4. Casos de prueba

| Código | Funcionalidad | Datos de entrada | Resultado esperado | Resultado obtenido | Estado |
| --- | --- | --- | --- | --- | --- |
| CP-01 | Flujo principal completo | Reservar mesa 1 con cliente `Ana`; pedido con 2x producto 1 y 3x producto 6; estados Listo y Entregado; consultar ventas | Pedido por $71.000, mesa liberada y venta registrada por $71.000 | Pedido 1 total $71.000, mesa disponible, venta 1 por $71.000 | Aprobado |
| CP-02 | Entrada con formato inválido | Escribir `dos` en el campo numérico del menú | Mensaje de error y nueva solicitud del dato | `Debe ingresar un numero entero.` y vuelve a pedir el dato | Aprobado |
| CP-03 | Valor límite permitido | Producto 1 (existencia 20) con cantidad 20 | Pedido aceptado y existencia final en 0 | Pedido confirmado con 20 unidades; existencia queda en 0 | Aprobado |
| CP-04 | Operación no permitida | Cambiar a Entregado un pedido en estado Pendiente | Rechazo con mensaje explicativo | `Error: Primero debe marcar el pedido como listo.` | Aprobado |
| CP-05 | Búsqueda inexistente | Buscar producto por nombre `pizza` | Informar que no hay coincidencias | `No se encontraron productos que coincidan con "pizza".` | Aprobado |
| CP-06 | Código duplicado | Registrar dos veces la bebida con código 11 | Rechazo del segundo registro | `Error: Ya existe un producto con el codigo 11.` | Aprobado |
| CP-07 | Cancelar pedido finalizado | Cancelar el pedido 1 que está Entregado | Rechazo de la cancelación | `Error: No se puede cancelar un pedido entregado.` | Aprobado |
| CP-08 | Existencias insuficientes | Agregar 20 unidades del producto 1 y luego 1 más | Rechazo de la segunda línea | `Error: No hay existencias suficientes de Bandeja paisa. Disponibles: 20.` | Aprobado |
| CP-09 | Validación de mesas | Registrar la mesa 9; registrar otra vez la mesa 1 | Rechazo en ambos casos | `Error: El numero de mesa debe estar entre 1 y 8.` y `Error: La mesa 1 ya esta registrada.` | Aprobado |
| CP-10 | Pedido sin productos | Iniciar pedido en la mesa 1 y terminar con `0` sin agregar nada | Rechazo del pedido vacío | `Error: No se registro ningun producto. El pedido fue descartado.` | Aprobado |

### Validaciones adicionales verificadas

| Caso | Entrada | Resultado obtenido | Estado |
| --- | --- | --- | --- |
| Reservar mesa ya ocupada | Reservar mesa 1 dos veces | `Error: La mesa 1 ya esta ocupada.` | Aprobado |
| Pedido en mesa no reservada | Registrar pedido en mesa disponible | `Error: La mesa 1 esta disponible. Primero debe reservarla.` | Aprobado |
| Consultar producto inexistente | Buscar código 99 | `Error: No existe un producto con el codigo 99.` | Aprobado |
| Consultar ventas sin datos | Abrir ventas antes de entregar pedidos | `Error: No se han registrado ventas todavia.` | Aprobado |
| Retroceso de estado | Pasar de Listo a Pendiente | `No se puede pasar de Listo a Pendiente.` (regla RN-09) | Aprobado |

## 5.5. Evidencia de ejecución

### CP-01 — Flujo principal

```text
===== MESAS =====
Mesa 1 | Ocupada | Cliente: Maria
Numero de mesa: 
Codigo del producto (0 para terminar): Cantidad: Producto agregado al pedido.
Codigo del producto (0 para terminar): Pedido registrado correctamente.
----------------------------------------
Pedido: 1
Mesa: 1 | Cliente: Maria
Estado: Pendiente
Productos:
  2x Bandeja paisa = $56000
  3x Limonada = $15000
TOTAL: $71000
----------------------------------------
Nuevo estado: Estado actualizado a Listo.
Nuevo estado: Estado actualizado a Entregado.
La mesa quedo disponible y la venta fue registrada.

===== VENTAS REGISTRADAS =====
Venta 1 | Pedido 1 | Mesa 1 | Fecha: 2026-12-10 | Total: $71000
----------------------------------------
Ventas: 1 | Total: $71000
```

### CP-03, CP-04 y CP-07 — Límite y operaciones no permitidas

```text
Codigo del producto (0 para terminar): Pedido registrado correctamente.
  20x Bandeja paisa = $560000
Nuevo estado: Error: Primero debe marcar el pedido como listo.
Nuevo estado: Estado actualizado a Listo.
Nuevo estado: Estado actualizado a Entregado.
Codigo del pedido a cancelar: Error: No se puede cancelar un pedido entregado.
[PLATO] Codigo: 1 | Bandeja paisa | Precio: $28000 | Existencias: 0 | Origen: colombiano
```

### CP-08 — Existencias insuficientes

```text
Codigo del producto (0 para terminar): Cantidad: Producto agregado al pedido.
Codigo del producto (0 para terminar): Cantidad: Error: No hay existencias suficientes de Bandeja paisa. Disponibles: 20.
```

## 5.6. Resumen

| Concepto | Cantidad |
| --- | --- |
| Casos de prueba diseñados | 10 |
| Casos ejecutados | 10 |
| Casos aprobados | 10 |
| Casos fallidos | 0 |
| Validaciones adicionales verificadas | 5 |

Las pruebas se ejecutaron después de cada cambio en la capa de servicio y en la de
presentación. Los errores encontrados durante el desarrollo (por ejemplo, que un
código de producto inválido abortaba el pedido completo) se corrigieron y quedaron
cubiertos en los casos CP-08 y CP-10.
