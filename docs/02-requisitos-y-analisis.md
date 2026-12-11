# Requisitos funcionales

Código | Requisito | Descripción | Prioridad | Criterio de aceptación
RF-01 | Gestión de productos | El sistema debe permitir registrar, consultar, modificar y eliminar productos del menú, incluyendo su código, nombre, descripción, precio y categoría. | Alta | Los productos pueden registrarse y consultarse correctamente. El sistema debe validar los datos y evitar códigos duplicados.
RF-02 | Clasificación de productos | El sistema debe permitir clasificar los productos del menú en dos categorías: platos y bebidas. | Media | Cada producto debe quedar asociado a una categoría válida y visualizarse según su clasificación.
RF-03 | Gestión de mesas | El sistema debe permitir registrar y consultar las mesas del restaurante, así como actualizar su estado entre disponible y ocupada. | Alta | Las mesas registradas pueden consultarse y su estado se actualiza correctamente según los pedidos asociados.
RF-04 | Gestión de pedidos | El sistema debe permitir crear pedidos asociados a una mesa, incorporar diferentes productos y especificar las cantidades solicitadas. | Alta | El pedido queda registrado con su respectiva mesa y el detalle de los productos seleccionados.
RF-05 | Administración de pedidos | El sistema debe permitir consultar los pedidos registrados, actualizar su estado y cancelar aquellos que no hayan sido finalizados. | Alta | Los pedidos muestran su información actualizada y las cancelaciones se realizan correctamente según su estado.
RF-06 | Cálculo de pedidos | El sistema debe calcular automáticamente los subtotales de los productos y el valor total de cada pedido según sus precios y cantidades. | Alta | Los subtotales y el total corresponden a las operaciones realizadas con los productos incluidos en el pedido.
RF-07 | Consulta de ventas | El sistema debe permitir consultar las ventas correspondientes a los pedidos que hayan sido finalizados y obtener el total acumulado de dichas ventas. | Alta | El sistema muestra las ventas registradas y calcula correctamente el valor total de los pedidos finalizados.

# Requisitos no funcionales

Código | Requisito | Descripción
RNF-01 | Usabilidad | El sistema debe contar con un menú de consola organizado, con opciones claras que faciliten la navegación y utilización de sus funcionalidades.
RNF-02 | Validación de datos | El sistema debe validar la información ingresada por el usuario, evitando campos vacíos, códigos duplicados, precios negativos y cantidades iguales o inferiores a cero.
RNF-03 | Compatibilidad | El sistema debe desarrollarse en Java y ser compatible con JDK 17 o versiones superiores.
RNF-04 | Organización del código | El proyecto debe implementar una arquitectura multicapa, separando las responsabilidades del modelo, repositorios, servicios y presentación.
RNF-05 | Mantenibilidad | Las clases y métodos deben estar organizados de manera que permitan realizar modificaciones y agregar funcionalidades sin afectar innecesariamente otros componentes.
RNF-06 | Manejo de errores | El sistema debe implementar mecanismos de manejo de excepciones para controlar entradas incorrectas y evitar interrupciones inesperadas durante su ejecución.

# Análisis del sistema

- Proceso 1. Gestión de productos

Actor: Administrador del restaurante.

Entradas: Código, nombre, descripción, precio y categoría del producto.

Proceso: El usuario selecciona la opción de gestión de productos y puede registrar, consultar, modificar o eliminar productos del menú.

Salidas: Confirmación de las operaciones y listado de productos registrados.

Posibles errores: Código duplicado, producto inexistente, datos incompletos o precio inválido.

- Proceso 2. Gestión de mesas

Actor: Administrador o mesero.

Entradas: Identificador de la mesa y estado correspondiente.

Proceso: El usuario consulta las mesas registradas y verifica su disponibilidad. El sistema actualiza el estado de cada mesa según los pedidos asociados.

Salidas: Listado de mesas con sus respectivos estados.

Posibles errores: Mesa inexistente, identificador duplicado o intento de asignar un pedido a una mesa ocupada.

- Proceso 3. Creación de pedidos

Actor: Mesero.

Entradas: Mesa seleccionada, productos del menú y cantidades solicitadas.

Proceso: El usuario selecciona una mesa disponible, agrega los productos al pedido e indica las cantidades correspondientes. El sistema registra el pedido y actualiza el estado de la mesa.

Salidas: Pedido registrado con su identificador, mesa asociada y detalle de productos.

Posibles errores: Mesa ocupada, producto inexistente, cantidad inválida o pedido sin productos.

- Proceso 4. Administración de pedidos

Actor: Mesero o administrador.

Entradas: Identificador del pedido y nuevo estado solicitado.

Proceso: El usuario consulta los pedidos registrados y puede actualizar su estado o cancelar un pedido que todavía no haya sido finalizado.

Salidas: Información actualizada del pedido y confirmación de la operación realizada.

Posibles errores: Pedido inexistente, intento de cancelar un pedido finalizado o cambio de estado no permitido.

- Proceso 5. Cálculo de subtotales y totales

Actor: Sistema (proceso automático).

Entradas: Productos seleccionados, precios y cantidades.

Proceso: El sistema multiplica el precio de cada producto por la cantidad solicitada y suma los subtotales para obtener el total del pedido.

Salidas: Subtotales individuales y valor total del pedido.

Posibles errores: Pedido sin productos o información incorrecta en los precios y cantidades.

- Proceso 6. Consulta de ventas

Actor: Administrador del restaurante.

Entradas: Solicitud de consulta de ventas.

Proceso: El sistema identifica los pedidos finalizados, consulta sus valores y calcula el total acumulado de las ventas.

Salidas: Listado de ventas correspondientes a pedidos finalizados y total acumulado.

Posibles errores: No existen ventas registradas o se presenta información inconsistente en los pedidos.

- Proceso 7. Gestión y control de las mesas

Actor: Mesero o administrador.

Entradas: Número o identificador de la mesa.

Proceso: El sistema debe mostrar las mesas registradas (máximo 8) para su consulta. El usuario selecciona una mesa para registrar un pedido y el sistema actualiza su estado a ocupada.

Salidas: Listado de las mesas con sus respectivos estados (disponible u ocupada).

Posibles errores: No existen ventas registradas o se presenta información inconsistente en los pedidos.


# Validaciones 

V-01. Verificar que los campos obligatorios estén completos, que el código no esté repetido y que el precio sea mayor que cero.

V-02. Comprobar que la mesa exista y que no se encuentre ocupada al momento de crear un nuevo pedido.

V-03. Verificar que la mesa exista y esté disponible, que los productos estén registrados y que las cantidades sean mayores que cero.

V-04. Comprobar que el pedido exista y que la operación solicitada sea válida según su estado actual.

V-05. Verificar que los productos tengan precios válidos y que las cantidades sean mayores que cero.

V-06. Verificar que los pedidos estén registrados y que su estado sea finalizado.

v-07. Verificar que el número de mesa esté entre 1 y 8 y que se encuentre disponible antes de asignarle un pedido.

# Reglas del negocio 

RN-01. Cada producto debe tener un código único 

RN-02. Una mesa puede estar disponible u ocupada. Una mesa con un pedido activo no puede recibir un nuevo pedido independiente.

RN-03. Todo pedido debe estar asociado a una mesa y contener al menos un producto.

RN-04. Un pedido finalizado no puede cancelarse. Al cancelar un pedido, la mesa asociada queda disponible si no tiene otros pedidos activos.

RN-05. El subtotal corresponde al precio unitario multiplicado por la cantidad. El total corresponde a la suma de todos los subtotales.

RN-06. Solamente los pedidos finalizados deben contabilizarse como ventas. Los pedidos pendientes o cancelados no se incluyen en el total.

RN-07. El restaurante cuenta con un máximo de 8 mesas, identificadas numéricamente del 1 al 8. El sistema no debe permitir registrar mesas adicionales ni asignar pedidos a mesas que no existan.

# Historias de usuario

HU-01. Gestión de productos
Como administrador del restaurante, quiero registrar, consultar, modificar y eliminar productos del menú, para mantener organizada y actualizada la información de los productos que ofrece el establecimiento.

Criterio de aceptación: El sistema debe permitir realizar las operaciones sobre los productos y validar que cada uno tenga un código único, un nombre, un precio válido y una categoría asignada.

HU-02. Clasificación de productos
Como administrador del restaurante, quiero clasificar los productos en platos y bebidas, para mantener organizado el menú y facilitar la consulta de sus diferentes categorías.

Criterio de aceptación: Cada producto registrado debe pertenecer a una de las categorías permitidas y el sistema debe permitir consultar los productos según su clasificación.

HU-03. Gestión de mesas
Como mesero, quiero consultar las mesas del restaurante y conocer su disponibilidad, para organizar la atención de los clientes y asignar correctamente los pedidos.

Criterio de aceptación: El sistema debe mostrar las mesas disponibles y ocupadas, actualizando su estado según los pedidos activos.

HU-04. Creación de pedidos
Como mesero, quiero crear pedidos asociados a una mesa y agregar diferentes productos con sus respectivas cantidades, para registrar correctamente las solicitudes realizadas por los clientes.

Criterio de aceptación: El sistema debe permitir crear un pedido cuando la mesa esté disponible, los productos existan y las cantidades ingresadas sean válidas.

HU-05. Administración de pedidos
Como mesero o administrador, quiero consultar, actualizar y cancelar pedidos, para llevar un seguimiento de su estado y controlar las solicitudes realizadas en el restaurante.

Criterio de aceptación: El sistema debe mostrar la información de cada pedido y permitir modificar su estado o cancelarlo siempre que cumpla las condiciones establecidas.

HU-06. Cálculo de pedidos
Como mesero, quiero que el sistema calcule automáticamente los subtotales y el total de cada pedido, para conocer el valor del consumo registrado en cada mesa.

Criterio de aceptación: El sistema debe multiplicar correctamente el precio de cada producto por su cantidad y sumar los subtotales para obtener el total.

HU-07. Consulta de ventas
Como administrador del restaurante, quiero consultar las ventas generadas por los pedidos finalizados, para conocer el total de los ingresos registrados en el sistema.

Criterio de aceptación: El sistema debe mostrar los pedidos finalizados y calcular el total acumulado sin incluir pedidos pendientes o cancelados en el dia.
