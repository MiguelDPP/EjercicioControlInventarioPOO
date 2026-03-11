# Sistema de Control de Inventarios en Java

**Autor:** Miguel David Portillo Padilla 

## Descripción

Programa de consola en Java que permite gestionar un inventario de productos.  
El sistema utiliza **ArrayList** para almacenar y administrar los productos y las ventas realizadas.

El programa funciona mediante un menú que se ejecuta en un bucle, permitiendo realizar múltiples operaciones antes de salir del sistema.

## Funcionalidades

1. Agregar producto  
   Permite agregar nuevos productos al inventario indicando:
    - nombre
    - cantidad disponible
    - precio por unidad

2. Actualizar existencias  
   Permite modificar la cantidad disponible de un producto existente en el inventario.

3. Mostrar inventario  
   Muestra la lista completa de productos con:
    - nombre
    - cantidad disponible
    - precio por unidad

4. Calcular valor total del inventario  
   Calcula el valor total del inventario sumando el valor de todos los productos almacenados.

5. Vender producto  
   Permite vender una cantidad determinada de un producto si existen unidades disponibles.

   Proceso:
    - Mostrar todos los productos con sus cantidades disponibles.
    - Seleccionar un producto.
    - Indicar la cantidad a vender.
    - La venta se realiza únicamente si hay suficiente inventario.

6. Mostrar ventas  
   Lista todas las ventas realizadas mostrando:
    - índice
    - nombre del producto vendido
    - cantidad
    - precio unitario
    - precio total

7. Anular venta  
   Permite cancelar una venta previamente realizada.

   Proceso:
    - Mostrar todas las ventas registradas.
    - Seleccionar la venta a anular.
    - Devolver las unidades vendidas al inventario.
    - Eliminar el registro de la venta.

8. Salir del programa  
   Permite finalizar la ejecución del sistema.

## Funcionamiento

- El programa se ejecuta dentro de un ciclo que mantiene activo el menú principal.
- Después de cada operación, el sistema vuelve al menú principal.
- Se manejan errores cuando el producto no existe o cuando no hay suficiente inventario para realizar una venta.