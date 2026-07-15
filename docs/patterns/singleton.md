# Singleton — `DatabaseConnection`

**Categoria:** Creacional

## Problema

La aplicacion tiene decenas de DAOs (`PacienteDAOImpl`, `MedicoDAOImpl`,
`CitaDAOImpl`, etc.) que necesitan una conexion JDBC a MySQL. Si cada uno
abriera su propia conexion con `DriverManager.getConnection(...)`:

- Se desperdiciarian recursos (una conexion TCP por DAO).
- La URL, usuario, password o timezone podrian quedar inconsistentes entre
  DAOs si alguien los copia y pega mal.
- No habria un punto unico para cerrar/reabrir la conexion si se cae.

## Solucion

[`DatabaseConnection`](../../src/main/java/com/hospital/singleton/DatabaseConnection.java)
se implementa como un **enum de un solo valor** (`INSTANCE`). La JVM
garantiza que un enum se instancia una unica vez de forma segura entre
hilos, sin necesidad de "double-checked locking" manual. Todo DAO obtiene
la conexion con `DatabaseConnection.getInstance().getConnection()`.

```java
public enum DatabaseConnection {
    INSTANCE;
    private Connection connection;
    public Connection getConnection() { ... }
}
```

## Diagrama de clases

```mermaid
classDiagram
    class DatabaseConnection {
        <<enum>>
        -Connection connection
        +getInstance() DatabaseConnection
        +getConnection() Connection
        +cerrarConexion() void
    }
    class PacienteDAOImpl
    class MedicoDAOImpl
    class CitaDAOImpl

    PacienteDAOImpl --> DatabaseConnection : usa
    MedicoDAOImpl --> DatabaseConnection : usa
    CitaDAOImpl --> DatabaseConnection : usa
```

## Evidencia en el codigo

- Definicion: [`singleton/DatabaseConnection.java`](../../src/main/java/com/hospital/singleton/DatabaseConnection.java)
- Uso: cualquier DAO, por ejemplo [`dao/PacienteDAOImpl.java`](../../src/main/java/com/hospital/dao/PacienteDAOImpl.java) linea `conn()`.
- Configuracion externa: [`config/AppConfig.java`](../../src/main/java/com/hospital/config/AppConfig.java) lee `db.properties`.

## Que mejora en el proyecto

Un unico punto de configuracion/mantenimiento de la conexion; los DAOs no
conocen detalles de JDBC (host, puerto, credenciales), solo piden "la"
conexion.
