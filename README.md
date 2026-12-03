# Sistema de Facturación con Descuentos por Categoría de Cliente en Java

## Descripción

Este proyecto implementa un sistema de facturación que utiliza **herencia, clases abstractas y polimorfismo** para aplicar descuentos según la categoría de cada cliente.

El sistema contempla tres categorías:

- **Cliente Regular:** recibe un descuento fijo del 5%.
- **Cliente Premium:** recibe un descuento del 15%, que aumenta al 20% cuando el subtotal alcanza los $100.000.
- **Cliente Corporativo:** recibe un descuento del 20%, que aumenta al 25% cuando el subtotal alcanza los $500.000.

La clase `Factura` trabaja con cualquier objeto de tipo `Cliente`, sin necesidad de comprobar a qué subclase pertenece. Cada cliente determina automáticamente el descuento que corresponde.

Además, se calcula el IVA del 21% sobre el subtotal después de aplicar el descuento.

## Funcionamiento del programa

El programa se desarrolla en las siguientes etapas:

1. Se crean diferentes clientes utilizando las clases derivadas de `Cliente`.
2. Se genera una factura para cada cliente.
3. Se agregan productos con sus respectivas cantidades y precios unitarios.
4. Se calcula el subtotal sumando los importes de los productos.
5. Se invoca el método `aplicarDescuento()` del cliente correspondiente.
6. Se calcula el subtotal con descuento.
7. Se aplica el IVA del 21%.
8. Se obtiene el total a pagar y se emite la factura.
9. Finalmente, se genera un resumen con la cantidad de facturas, los descuentos otorgados y el total facturado.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `Cliente` | Clase abstracta que define los atributos y métodos comunes de los clientes. |
| `ClienteRegular` | Implementa un descuento fijo del 5%. |
| `ClientePremium` | Implementa un descuento base del 15% y un descuento del 20% para compras desde $100.000. |
| `ClienteCorporativo` | Implementa un descuento del 20% y del 25% para compras desde $500.000. |
| `Factura` | Administra los productos, calcula descuentos, IVA y total a pagar, y emite las facturas. |
| `Main` | Contiene las pruebas del sistema y genera el resumen final. |

## Pruebas realizadas

### 1. Misma compra, distintos clientes

Se realiza la misma compra para tres categorías de clientes:

| Producto | Cantidad | Precio unitario | Importe |
|---|---:|---:|---:|
| Camisa lisa | 2 | $15.000 | $30.000 |
| Pantalón | 1 | $35.000 | $35.000 |
| **Subtotal** | | | **$65.000** |

Resultados según la categoría:

| Cliente | Descuento | IVA (21%) | Total |
|---|---:|---:|---:|
| Laura Gómez (Regular) | $3.250 | $12.967,50 | $74.717,50 |
| Carlos Pérez (Premium) | $9.750 | $11.602,50 | $66.852,50 |
| Marta Díaz (Corporativo) | $13.000 | $10.920 | $62.920 |

### 2. Cambio de categoría

Se compara una compra de $120.000 realizada por Julián Torres antes y después de su ascenso de categoría.

| Categoría | Descuento | IVA (21%) | Total |
|---|---:|---:|---:|
| Regular | $6.000 (5%) | $23.940 | $137.940 |
| Premium | $24.000 (20%) | $20.160 | $116.160 |

El descuento Premium aumenta al 20% porque la compra alcanza el umbral de $100.000.

### 3. Compra corporativa por volumen

Marta Díaz realiza una compra de 10 uniformes de trabajo a $60.000 cada uno.

| Concepto | Importe |
|---|---:|
| Subtotal | $600.000 |
| Descuento corporativo (25%) | -$150.000 |
| Subtotal con descuento | $450.000 |
| IVA (21%) | $94.500 |
| **Total a pagar** | **$544.500** |

Se aplica el descuento por volumen porque el subtotal alcanza los $500.000.

## Resumen final esperado

Al finalizar las pruebas, el programa debe mostrar:

| Indicador | Resultado |
|---|---:|
| Facturas emitidas | 6 |
| Descuentos otorgados | $206.000 |
| Total facturado | $1.003.090 |

## Conceptos de programación aplicados

- **Abstracción:** utilización de la clase abstracta `Cliente`.
- **Herencia:** creación de `ClienteRegular`, `ClientePremium` y `ClienteCorporativo` a partir de `Cliente`.
- **Polimorfismo:** aplicación de diferentes descuentos mediante el mismo método `aplicarDescuento()`.
- **Sobrescritura de métodos:** implementación personalizada de `aplicarDescuento()` y `getCategoria()`.
- **Encapsulamiento:** utilización de atributos privados y métodos de acceso.
- **Clases internas:** definición de `Linea` dentro de `Factura`.
- **Colecciones:** utilización de `ArrayList` y `List` para almacenar facturas y líneas.
- **Atributos estáticos:** generación de números de factura consecutivos mediante `proximoNumero`.
- **Cálculos financieros:** aplicación de descuentos e IVA.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `ArrayList` y `List`.
- Programación orientada a objetos (POO).

## Ejecución del proyecto

<img width="751" height="693" alt="image" src="https://github.com/user-attachments/assets/e260fefc-f58e-4a07-bc34-334c478e8423" />
<img width="759" height="835" alt="image" src="https://github.com/user-attachments/assets/1ecc80e6-c24f-41c1-ae51-d9b9e0f66e66" />

## Estructura del proyecto

```text
SistemaFacturacion/
├── src/
│   └── SistemaFacturacion/
│       ├── Cliente.java
│       ├── ClienteRegular.java
│       ├── ClientePremium.java
│       ├── ClienteCorporativo.java
│       ├── Factura.java
│       └── Main.java
└── README.md
```

## Objetivo del ejercicio

Comprender cómo aplicar herencia, abstracción y polimorfismo en un sistema de facturación.

El ejercicio demuestra cómo una clase abstracta permite definir un comportamiento común y cómo las clases derivadas pueden implementar reglas diferentes sin modificar la lógica principal de facturación.
