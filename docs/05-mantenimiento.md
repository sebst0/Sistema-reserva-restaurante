# 7. Mantenimiento y retrospectiva

## 7.1. Limitaciones conocidas de la versión entregada

| # | Limitación | Impacto |
| --- | --- | --- |
| 1 | La información se guarda únicamente en memoria (`ArrayList` dentro de los repositorios). | Al cerrar la aplicación se pierden productos, mesas, pedidos y ventas. |
| 2 | Interfaz exclusivamente de consola. | No hay validación visual ni uso con mouse; depende de escribir opciones numéricas. |
| 3 | No existe autenticación ni separación real de roles. | El "Administrador" y el "Mesero" del análisis comparten el mismo menú. |
| 4 | Las pruebas son manuales y están documentadas en `docs/04-pruebas.md`. | No hay pruebas automatizadas que se ejecuten en cada cambio. |
| 5 | Los valores monetarios usan `double`. | Puede producir diferencias de centavos en cálculos muy grandes. |
| 6 | No se puede modificar la categoría ni el contenido de una bebida después de crearla. | Para cambiarlo hay que eliminar el producto y volver a registrarlo. |
| 7 | Si el usuario abandona la creación de un pedido, la mesa queda reservada. | Hay que liberarla manualmente desde el menú de mesas. |

## 7.2. Errores menores pendientes

- Los textos se dejaron sin tildes a propósito para evitar problemas de codificación
  en la consola de Windows (code page 850). En una consola UTF-8 se podrían restaurar.
- Los mensajes de error no tienen códigos internos (`ERR-001`), solo texto.
- `Pedido.describir()` imprime la fecha con formato ISO (`2026-12-10`); se podría
  formatear como `dd/MM/yyyy`.

## 7.3. Mejoras o funcionalidades futuras

1. **Persistencia.** Guardar productos, pedidos y ventas en archivos de texto o CSV
   al cerrar y recuperarlos al iniciar, y luego migrar a una base de datos relacional
   (SQLite o MySQL) encapsulando el cambio dentro de los repositorios.
2. **Interfaz gráfica o web.** Reemplazar `view` por una interfaz Swing/JavaFX o por
   una API REST, sin tocar `service` ni `repository`.
3. **Autenticación y roles.** Iniciar sesión como Administrador o Mesero y habilitar
   solo las opciones que correspondan a cada rol.
4. **Pruebas automatizadas.** Incorporar JUnit para cubrir los casos de
   `docs/04-pruebas.md` y ejecutarlos con Maven o Gradle.
5. **Reportes.** Ventas por rango de fechas, producto más vendido, promedio por
   pedido y cierre de caja diario.
6. **Facturación.** Generar un comprobante por pedido entregado y permitir su
   impresión o exportación a PDF.
7. **Inventario de ingredientes.** Descontar insumos según la receta de cada plato.

## 7.4. Cambios importantes respecto al diseño inicial

| Diseño inicial | Versión entregada | Motivo |
| --- | --- | --- |
| Un único `Main.java` con todas las clases | Cinco capas separadas y 26 archivos | Cumplir la arquitectura multicapa y separar responsabilidades |
| Estado del pedido y de la mesa como `String` | Enumeraciones `EstadoPedido` y `EstadoMesa` | Evitar errores de tipeo y permitir comparar estados |
| `Venta` y `VentaRepository` declarados pero sin uso | La venta se genera automáticamente al entregar el pedido | Cumplir RF-07 y RN-06 |
| `Producto` sin descripción | Atributo `descripcion` agregado | RF-01 lo exige explícitamente |
| 5 mesas fijas en el código | 5 mesas iniciales y registro de hasta 8 | Cumplir RF-03 y RN-07 |
| Sin validación de códigos duplicados | Validación centralizada en los servicios | Cumplir RN-01 |
| Nombre del sistema distinto en cada documento | `FoodControl` en todo el sistema | Evitar inconsistencias en la entrega |
| Diagrama UML solo con atributos | Diagrama con métodos, visibilidades, multiplicidades y capas | El diagrama debe coincidir con el código |

## 7.5. Decisiones que facilitarían continuar el desarrollo

- **Inyección de dependencias por constructor**: `Main` es el único lugar donde se
  construyen los objetos, así que reemplazar un repositorio en memoria por uno con
  persistencia no requiere tocar servicios ni vistas.
- **Contratos de repositorio**: si se agrega una interfaz por repositorio, el cambio a
  base de datos queda aislado en una nueva implementación.
- **Una sola clase `Consola`** para toda la entrada/salida: cambiar el formato de salida
  o capturar la salida en pruebas se hace en un único punto.
- **Reglas concentradas en `service`**: cualquier cambio de política del restaurante
  (por ejemplo, permitir pedidos sin reservar mesa) se aplica en un solo método.

## 7.6. Lecciones aprendidas

1. **La separación por capas no es poner nombres de carpetas.** El primer intento tenía
   `view` y `service` como carpetas vacías con toda la lógica en `Main`. Recién cuando
   las reglas se movieron a los servicios y las validaciones se distribuyeron, el código
   dejó de ser un monolito.
2. **Los repositorios deben ser tontos.** Al principio se intentó validar dentro del
   repositorio; eso mezclaba almacenamiento con reglas de negocio y hacía difícil
   reutilizarlo.
3. **Construir la funcionalidad incompleta cuesta más.** Se declararon `Venta` y
   `VentaRepository` sin usarlos; fue necesario integrarlos recién al implementar RF-07.
4. **Los datos de prueba deben existir desde el inicio.** Sin `DatosIniciales` cada
   prueba manual implicaba registrar diez productos antes de validar el flujo principal.
5. **El diagrama se desactualiza en silencio.** El UML inicial mostraba atributos que
   el código nunca tuvo; mantenerlo junto al código evita que la documentación mienta.

## 7.7. Estado del repositorio

- Rama de entrega: `main`.
- El desarrollo se organizó en ramas por funcionalidad (`docs/01-planeacion`,
  `02-requisitos-y-analisis`, `03-diseno-y-arquitectura`, `model`, `repository`,
  `codigo-java`), luego consolidadas en una rama de integración y finalmente en `main`.
- Los archivos compilados (`out/`, `bin/`, `*.class`) están excluidos por `.gitignore`.
- Pendiente para el equipo: completar en `docs/01-planeacion.md` los nombres de los
  integrantes junto a cada rol definido. *(Resuelto: el proyecto quedó a cargo de un
  único integrante, registrado en la sección 7 de ese documento.)*
