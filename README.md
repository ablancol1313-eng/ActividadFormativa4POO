# Sistema de Gestión de Inventarios

## Actividad Formativa 4 - Programación Orientada a Objetos

## Descripción del proyecto

Este proyecto consiste en el desarrollo de un sistema de gestión de inventarios utilizando los principios fundamentales de la Programación Orientada a Objetos en Java.

El sistema permite manejar diferentes tipos de productos mediante el uso de herencia, clases abstractas, interfaces y polimorfismo.

## Objetivo

Aplicar los conceptos de programación orientada a objetos para crear una estructura donde diferentes tipos de productos puedan compartir características y comportamientos comunes.

## Tecnologías utilizadas

- Java JDK 26
- Visual Studio Code
- Git
- GitHub

## Estructura del proyecto
ActividadFormativa4POO

├── Main.java
├── Producto.java
├── Descuento.java
├── Electronico.java
├── Alimento.java
└── Ropa.java
## Conceptos aplicados

### Clase abstracta

Se creó la clase abstracta `Producto`, la cual contiene los atributos comunes de todos los productos:

- Nombre
- Precio
- Cantidad

Además define el método abstracto:
mostrarInformacion() 

### Interfaz

Se creó la interfaz `Descuento`, la cual establece el método:
aplicarDescuento()

Este comportamiento es implementado por los diferentes tipos de productos.

### Herencia

Las clases:

- Electronico
- Alimento
- Ropa

heredan las propiedades y métodos de la clase padre `Producto`.

### Polimorfismo

El polimorfismo se implementa mediante un arreglo de tipo:
Producto[]

que permite almacenar objetos de diferentes clases derivadas y ejecutar sus propios métodos mediante sobrescritura.

## Funcionamiento

El programa crea diferentes productos:

- Productos electrónicos
- Productos alimenticios
- Productos de ropa

Posteriormente muestra la información de cada uno y calcula el valor del inventario.

## Autor

Ana Patricia Blanco López

Actividad Formativa 4  
Programación Orientada a Objetos