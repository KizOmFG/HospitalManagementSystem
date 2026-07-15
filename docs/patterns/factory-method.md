# Factory Method — `UsuarioFactory`

**Categoria:** Creacional

## Problema

El modulo de Seguridad debe crear 4 tipos de usuario (Administrador,
Doctor, Recepcionista, Paciente). Todos comparten campos comunes (nombre,
email, password), pero cada uno tiene un rol distinto y, potencialmente,
reglas propias de creacion. Un metodo `crearUsuario(String tipo, ...)` con
un `switch` sobre un String seria fragil (errores de tipeo) y violaria el
principio Abierto/Cerrado: cada rol nuevo obligaria a editar ese metodo.

## Solucion

[`UsuarioFactory`](../../src/main/java/com/hospital/factory/UsuarioFactory.java)
es una clase abstracta con un metodo plantilla `crearUsuario(datos, password)`
que ejecuta los pasos comunes (armar el objeto `Usuario`, hashear el
password) y delega en el metodo factory abstracto `obtenerRol()` la
decision de que rol concreto asignar. Cuatro subclases
(`AdministradorFactory`, `DoctorFactory`, `RecepcionistaFactory`,
`PacienteFactory`) solo implementan ese metodo.
[`FactoryProvider`](../../src/main/java/com/hospital/factory/FactoryProvider.java)
mantiene el registro `RolTipo -> UsuarioFactory`.

## Diagrama de clases

```mermaid
classDiagram
    class UsuarioFactory {
        <<abstract>>
        +crearUsuario(datos, password) Usuario
        #obtenerRol()* RolTipo
    }
    class AdministradorFactory
    class DoctorFactory
    class RecepcionistaFactory
    class PacienteFactory
    class FactoryProvider {
        +obtenerFactory(RolTipo) UsuarioFactory
    }

    UsuarioFactory <|-- AdministradorFactory
    UsuarioFactory <|-- DoctorFactory
    UsuarioFactory <|-- RecepcionistaFactory
    UsuarioFactory <|-- PacienteFactory
    FactoryProvider ..> UsuarioFactory : crea/entrega
```

## Evidencia en el codigo

- [`factory/UsuarioFactory.java`](../../src/main/java/com/hospital/factory/UsuarioFactory.java) (metodo plantilla)
- [`factory/FactoryProvider.java`](../../src/main/java/com/hospital/factory/FactoryProvider.java) (registro `RolTipo -> Factory`)
- Consumidor: [`service/UsuarioServiceImpl.java`](../../src/main/java/com/hospital/service/UsuarioServiceImpl.java) metodo `registrar(...)`
- Pruebas: [`factory/UsuarioFactoryTest.java`](../../src/test/java/com/hospital/factory/UsuarioFactoryTest.java)

## Que mejora en el proyecto

Agregar un quinto rol es agregar una clase nueva y una linea en el registro,
sin tocar `UsuarioServiceImpl` (evidencia de OCP, ver [`solid.md`](solid.md)).
