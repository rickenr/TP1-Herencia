# Trabajo Practico - Modelado de Clientes Bancarios

Implementacion en Java 21 del trabajo practico "Modelado de Clientes Bancarios utilizando Programacion Orientada a Objetos.

## Estructura

- `Cliente`: clase base abstracta con los datos comunes del cliente.
- `ClientePersonaFisica`: agrega fecha de nacimiento, profesion e ingresos.
- `ClienteEmpresa`: agrega rubro y representante legal.
- `ClientePremium`: extiende `ClientePersonaFisica` para representar un nivel preferencial de servicio.

## Supuestos de modelado

- Los datos realmente comunes a todos los clientes se ubicaron en la clase base: `id`, `nombre`, `apellidoORazonSocial`, `documentoOCuit`, `direccion`, `telefono`, `correoElectronico` y `fechaAlta`.
- Se dejo una implementacion simple, con `Cliente` como clase abstracta y `toString()` abstracto implementado en cada clase hija.
- En `ClienteEmpresa`, el atributo `nombre` de la base se usa como nombre comercial y `apellidoORazonSocial` como razon social.
- `ClientePremium` se modelo como una especializacion de `ClientePersonaFisica`, lo que permite mostrar una segunda capa de herencia y mantiene clara la diferencia entre cliente comun y cliente preferencial.

## Compilacion y ejecucion

-java -cp out com.utn.banco.Main