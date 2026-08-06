# Sistema CRUD de Clientes

CRUD clásico de clientes (Java + MySQL) para el curso de **Bases de Datos**.

## Funcionalidades

Crear, listar, actualizar, eliminar y buscar clientes por nombre (`LIKE`).

## Estructura

```
src/
├── dao/ConexionBD.java, ClienteDAO.java
└── app/Main.java
```

## Base de datos

[`database/clientes.sql`](database/clientes.sql): tabla `CLIENTES`.

## Cómo ejecutarlo

```bash
mysql -u root -p < database/clientes.sql
javac -d bin -cp "lib/mysql-connector-j-9.5.0.jar" src/dao/*.java src/app/*.java
java -cp "bin;lib/mysql-connector-j-9.5.0.jar" app.Main
```

> Compilado y verificado con `javac` sin errores; conexión real a MySQL no probada en este entorno (sin servidor corriendo, como acordamos).

## Capturas

_Pendiente: agregar capturas en `capturas/`._

## Licencia

MIT — ver [LICENSE](LICENSE).
