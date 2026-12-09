**Nombre del proyecto:** programa de inventario.

## **Problema:**

En muchos restaurantes, el control de los productos e ingredientes disponibles se realiza de manera manual, utilizando cuadernos, hojas de cálculo o registros poco organizados. Esta situación puede generar dificultades para conocer las cantidades existentes, identificar productos agotados y calcular el valor total del inventario.

La falta de un sistema organizado puede ocasionar errores en el registro de productos, duplicidad de información, pérdidas económicas y dificultades para tomar decisiones sobre la compra de nuevos insumos. Además, cuando no se conoce con precisión la cantidad de productos disponibles, se corre el riesgo de quedarse sin ingredientes necesarios para la preparación de los alimentos.

Por esta razón, se propone desarrollar un Sistema de Inventario de un Restaurante en Java, que permita registrar, consultar y listar los productos, validar la información ingresada y calcular el valor total del inventario. De esta manera, se busca mejorar la organización, facilitar el control de los productos disponibles y contribuir a una administración más eficiente de los recursos del restaurante.

## **USUARIOS:**

|usuarios|descripcion|interaccion con el sistema|
|--------|-----------|--------------------------|
|Administrador del restaurante|Persona encargada de supervisar y controlar el inventario.|Registra productos, consulta existencias, busca productos y revisa el valor total del inventario.|
Encargado del inventario|Persona responsable de mantener actualizada la información de los productos.|Registra nuevos productos, consulta cantidades disponibles y verifica la información almacenada.|
Propietario del restaurante|Persona que supervisa los recursos y la administración del negocio.|Consulta los productos registrados y el valor total del inventario para conocer el estado de los recursos.
----------------------------------------------------





## **OBJETIVO GENERAL:**

alcanzar a crear una aplicacion capaz de registrar todos los movimientos del restaurante en el dia, como las reservas y lo que consume cada cliente en estas mismas, generando un inventario de los ingresos que entraron en el dia de manera ordenada.

el cliente puede llamar al restaurante, y decidir que mesa quiere y la comida que desea pedir, el programa lo que va a hacer es registrar la reservacion y la comida, guardandola para dar un inventario de los consumos y las reservas que se hicieron en el dia.

## **ALCANCE:**

tendra alcance de los administrativos, en donde el administrador puede acceder a este programa y reservar las mesas por los clientes, generando una factura de su mesa. el nombre del cliente y el pedido de comida y bebida que se hizo.

El sistema permitirá:
- Registrar productos con código, nombre, precio y cantidad.
- Validar que el código sea positivo y único, que el nombre no esté vacío, que el precio sea mayor que cero y que la cantidad no sea negativa.
- Almacenar hasta 20 productos.
- Mostrar la lista de productos registrados.
- Buscar productos mediante su código.
- Calcular el valor total del inventario, multiplicando el precio por la cantidad de cada producto.
- Informar al usuario cuando los datos ingresados sean incorrectos o se intente superar la capacidad máxima.

## **FUERA DE ALCANCE:** 

fuera de nuestro alcance quedó que el programa sea para los clientes, en donde ellos mismos puedan reservar sus mesas, y agendar su pedido, en vez de eso tienen que llamar o acercarse al restaurante para hacer la reserva.

La primera versión del Sistema de Inventario de un Restaurante se limitará al registro y consulta básica de productos. Por lo tanto, no incluirá las siguientes funcionalidades:
- Gestión de usuarios: creación de cuentas, inicio de sesión, contraseñas o permisos diferenciados.
- Persistencia de datos: conexión a bases de datos o almacenamiento permanente en archivos. La información se perderá al cerrar el programa.
- Gestión de ventas: registro de pedidos, ventas, facturación o comprobantes.
- Gestión de compras y proveedores: órdenes de compra, datos de proveedores o recepción de mercancía.
- Control avanzado de existencias: alertas automáticas de productos agotados, fechas de vencimiento, lotes o movimientos históricos.
- Reportes avanzados: generación o exportación de informes a Excel o PDF.
- Interfaz gráfica o aplicación web: el sistema funcionará únicamente mediante la consola de Java.
- Integración con otros sistemas: conexión con cajas registradoras, plataformas de pedidos o sistemas contables.

## **INTEGRANTES Y RESPONSABILIDADES**

INTEGRANTE 1 (Daniel Pérez): *es el encargado de crear las clases relacionadas con los productos, como la clase de bebida y la comida*

INTEGRANTE 2 (Adrian felipe)

## **CRONOGRAMAS:**
1. **(5 de nov-6 de nov)** *analisis de sistema e implementacion del diseño, como la arquitectura*

2. **(6 de nov - 7 de nov)** *se empieza con el desarrolo del modelo y los datos que se requieren.*

3. **(8 de nov - 9 de nov)** *se crea el sistema como tal, con su codigo y que sea funcional*

4. **(9 de nov - 10 de nov)** *pruebas, guardar datos y cierre del sistema, en donde se hace entrega final del proyecto*

se estima que cada dia se vaya creando una clase para la elaboracion del codigo en vs code, luego de esto, dedicar un dia para la creacion del diseño, que seria el diseño UML y la estructura que se va a utilizar.

## **RIESGOS:**

|Riesgo|Probabilidad|Impacto|Acción preventiva|
|------|------------|-------|-----------------|
Retrasos en el desarrollo por falta de tiempo|	Alta|	Alto|	Distribuir las tareas y establecer fechas de entrega para cada funcionalidad.|
Errores en el código Java|	Media|	Alto|	Realizar pruebas constantes para detectar y corregir errores.|
Problemas al integrar las diferentes clases|	Alta|	Alto|	Definir previamente la estructura de las clases y unir los avances progresivamente.|
Pérdida de información de los productos|	Media|	Alto|	Realizar copias de seguridad y verificar el almacenamiento de los datos.|
Falta de coordinación entre los integrantes|	Media|	Alto|	Asignar responsabilidades específicas y mantener una comunicación constante.|
Incumplimiento de las funcionalidades solicitadas|	Media|	Alto|	Priorizar las funciones esenciales: registrar, consultar, buscar y actualizar productos.|
Errores al ingresar cantidades o precios|	Media|	Medio|	Implementar validaciones para evitar datos incorrectos o valores negativos.|
-----------------------------------------------------





