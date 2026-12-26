# Gestor de Clientes Java

Versión inicial del módulo administrativo desarrollada con Java Swing y JDBC para MySQL.

## Requisitos

* JDK 21 o superior.
* Apache Maven.
* MySQL Server.
* Base de datos `gestion\_clientes` y tabla `cliente` existentes.

## Columnas usadas

`ID\_Cliente`, `NIT`, `Razon\_Social`, `Direccion`, `Estado`, `Fecha\_Modificacion`.

Se presupone que `ID\_Cliente` es clave primaria autoincremental.

## Conexión

Por defecto:

* URL: `jdbc:mysql://localhost:3306/gestion\_clientes`
* Usuario: `root`
* Contraseña: vacía.

Configura las variables de entorno `DB\_URL`, `DB\_USER` y `DB\_PASSWORD` para utilizar otros datos. No subas contraseñas al repositorio.

## Ejecución

Importa la carpeta como proyecto Maven en NetBeans, IntelliJ IDEA o Eclipse. Espera a que Maven descargue MySQL Connector/J y ejecuta `com.electra.gestorclientes.Main`.

## Operaciones

Consulta con filtros, inserción, actualización y eliminación lógica (marca el cliente como Inactivo).

## Alcance y pendientes

Esta primera versión se conecta solo a MySQL; no replica la sincronización SQLite del proyecto C#. La eliminación es lógica: actualiza `Estado` a `Inactivo` y conserva el registro histórico. El fragmento original compartido no incluye el esquema completo ni la sesión de usuario; por eso la integración de la tabla `evento` y la auditoría queda pendiente de confirmar con el DDL real.

