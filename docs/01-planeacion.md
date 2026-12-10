# 1. Nombre del proyecto

**FoodControl – Sistema de Gestión de un Restaurante**

# 2. Problema

En muchos restaurantes, el registro de pedidos, la administración de los productos del menú y el control de las mesas se realizan de manera manual, esta situación puede generar errores al tomar pedidos, dificultades para calcular el valor de las cuentas, confusiones sobre la disponibilidad de las mesas y falta de control sobre las ventas realizadas.

Ante esta necesidad, se plantea desarrollar FoodControl, un sistema que permita organizar y facilitar las principales actividades administrativas de un restaurante, centralizando la información de sus productos, mesas, pedidos y ventas.

# 3. Usuarios

Administrador: encargado de gestionar los productos del menú, consultar las ventas y supervisar las operaciones del restaurante.

Mesero: encargado de consultar las mesas disponibles, registrar pedidos, agregar productos y consultar el estado de los pedidos.

# 4. Objetivo general

Desarrollar FoodControl, un sistema de gestión de restaurantes en Java que mediante una aplicación de consola y una arquitectura multicapa basada en Programación Orientada a Objetos, facilite el manejo de mesas, el registro de pedidos y el seguimiento de las ventas, incorporando mecanismos de validación y pruebas que aseguren el correcto funcionamiento del aplicativo, junto con el uso de Git/GitHub para el control de versiones.

# 5. Alcance

- Registro, consulta, modificación y eliminación de productos del menú.
- Clasificación de productos en platos y bebidas.
- Registro y consulta de mesas del restaurante.
- Control del estado de las mesas, identificando cuáles están disponibles y ocupadas.
- Creación de pedidos asociados a una mesa.
- Incorporación de diferentes productos y cantidades en cada pedido.
- Cálculo automático de subtotales y totales de los pedidos.
- Consulta, actualización de estado y cancelación de pedidos.
- Consulta del total de ventas correspondientes a los pedidos finalizados.

# 6. Fuera de alcance

- Desarrollo de una interfaz gráfica.
- Implementación de una base de datos.
- Pagos electrónicos o integración con plataformas bancarias.
- Gestión de domicilios y entregas a domicilio.
- Sistema de reservas anticipadas de mesas.
- Control detallado de inventario de ingredientes.
- Generación de facturas electrónicas.
- Integración con impresoras de recibos.

# 7. Integrantes y responsabilidades

1. Líder del Proyecto: Coordinación de las actividades del equipo, organización del cronograma, supervisión de los avances y verificación del cumplimiento de los objetivos establecidos.

2. Desarrollador de Lógica y Datos: Diseño e implementación de las clases del modelo, gestión de estructuras de datos y desarrollo de las funcionalidades relacionadas con el registro, consulta, modificación y eliminación de productos.

3. Desarrollador de Funcionalidades: Implementación de la gestión de mesas, registro y administración de pedidos, cálculo de totales de consumo y desarrollo de las reglas de negocio del restaurante.

4. Responsable de Calidad y Documentación: Elaboración y actualización de la documentación, diseño del diagrama UML, ejecución de pruebas, verificación del funcionamiento del sistema y apoyo en la integración de los componentes del aplicativo.

# 8. Cronograma

(4 de dic - 7 de dic) analisis de sistema e implementacion del diseño, como la arquitectura

(8 de dic) se empieza con el desarrolo del modelo y los datos que se requieren.

(9 de dic - 10 de dic) se crea el sistema como tal, con su codigo y que sea funcional

(10 de dic) pruebas, guardar datos y cierre del sistema, en donde se hace entrega final del proyecto

se estima que cada dia se vaya creando una clase para la elaboracion del codigo en vs code, luego de esto, dedicar un dia para la creacion del diseño, que seria el diseño UML y la estructura que se va a utilizar.

# 9. Riesgos principales

| Riesgo | Probabilidad | Impacto | Acción preventiva |
|---|---|---|---|
| Dificultades al implementar las relaciones entre clases | Media | Alto | Diseñar previamente el diagrama UML y revisar las relaciones antes de programar. |
| Errores al integrar los diferentes módulos | Alta | Alto | Realizar integraciones frecuentes y probar cada funcionalidad. |
| Dificultades con la herencia y el polimorfismo | Media | Medio | Revisar los conceptos de POO y realizar pruebas con las clases involucradas. |
| Falta de tiempo para completar todas las funcionalidades | Media | Alto | Priorizar los requisitos principales y distribuir las actividades. |
| Disponibilidad limitada de los integrantes | Media | Medio | Establecer fechas de seguimiento y mantener comunicación entre el equipo. | 
| Pérdida de información por cierre inesperado | Alta | Alto | Implementar un manejo adecuado de excepciones y documentar que la información no se conserva después de cerrar el aplicativo. |
| Desactualización del diagrama UML | Media | Medio | Mantener actualizado el diagrama UML conforme se realicen modificaciones en las clases, atributos y métodos del proyecto. |
