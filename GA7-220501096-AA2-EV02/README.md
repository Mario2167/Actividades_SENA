# Sistema de Gestión de Clientes Electra – AA2-EV02

Módulo web de Gestión de Clientes desarrollado con Java Servlets, JSP, HTML, JDBC y MySQL. El proyecto es una continuación del módulo Clientes de Electra; no representa un sistema independiente.

## Requisitos
- JDK 21
- Apache Maven 3.9 o superior
- Apache Tomcat 10.1
- MySQL 8.x
- Base de datos `gestion_clientes` y tabla `cliente` con las columnas indicadas abajo.

## Estructura de tabla utilizada
Este módulo utiliza el mismo esquema reducido del ejercicio AA2-EV01:
- `ID_Cliente` (clave primaria, autoincremental)
- `NIT`
- `Razon_Social`
- `Direccion`
- `Estado`
- `Fecha_Modificacion`

Si la tabla real tiene nombres o tipos diferentes, ajustar las consultas de `ClienteDAO` antes de ejecutar.

Ejemplo de creación para una base de datos de pruebas (ejecutar solo si todavía no existe la tabla):

```sql
CREATE DATABASE IF NOT EXISTS gestion_clientes;
USE gestion_clientes;

CREATE TABLE IF NOT EXISTS cliente (
  ID_Cliente INT AUTO_INCREMENT PRIMARY KEY,
  NIT VARCHAR(30) NOT NULL UNIQUE,
  Razon_Social VARCHAR(150) NOT NULL,
  Direccion VARCHAR(200),
  Estado VARCHAR(30) NOT NULL DEFAULT 'Activo',
  Fecha_Modificacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    ON UPDATE CURRENT_TIMESTAMP
);
```

## Configuración de conexión
La aplicación lee estas variables de entorno:
- `DB_URL` (opcional; por defecto `jdbc:mysql://localhost:3306/gestion_clientes?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true`)
- `DB_USER` (por defecto `root`)
- `DB_PASSWORD` (por defecto vacío)

En PowerShell, antes de iniciar Tomcat desde esa misma terminal:

```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="TU_CLAVE"
$env:DB_URL="jdbc:mysql://localhost:3306/gestion_clientes?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
```

No publicar credenciales reales en GitHub.

## Compilar y desplegar
Desde la carpeta del proyecto:

```bash
mvn clean package
```

Se genera `target/gestor-clientes-web.war`. Copiar ese WAR a `apache-tomcat-10.1.x/webapps/` e iniciar Tomcat. Abrir:

`http://localhost:8080/gestor-clientes-web/clientes`

## Funcionalidades implementadas
- Consulta y listado de clientes (GET).
- Formulario de creación (GET) y registro (POST).
- Formulario de edición (GET) y actualización (POST).
- Inactivación lógica del cliente (POST), sin borrar físicamente el registro.
- Consultas JDBC con `PreparedStatement`.

## Métodos HTTP
- GET `/clientes`: lista clientes.
- GET `/clientes?accion=nuevo`: muestra formulario.
- POST `/clientes` con `accion=crear`: registra.
- GET `/clientes?accion=editar&id=...`: carga datos.
- POST `/clientes` con `accion=actualizar`: actualiza.
- POST `/clientes` con `accion=inactivar`: cambia el estado.

El formulario usa HTML y los resultados se presentan mediante JSP. Para la evidencia, documentar y grabar las pruebas reales una vez configurada la conexión.
