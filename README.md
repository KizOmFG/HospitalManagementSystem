# 🏥 Hospital Management System

Proyecto Final – Diseño de Patrones de Software

- **Versión:** 1.0
- **Lenguaje:** Java 21
- **Interfaz:** Java Swing
- **Persistencia:** JDBC + MySQL 8
- **Arquitectura:** MVC + Capas + Patrones de Diseño (Maven, `src/main/java` estándar)

## 📖 Descripción

Sistema de escritorio para la gestión de los procesos principales de un
hospital (pacientes, médicos, especialidades, citas, historias clínicas,
farmacia, pagos, usuarios/roles y reportes), construido para demostrar la
aplicación de **POO**, **principios SOLID** y **patrones de diseño GoF**
sobre una arquitectura en capas.

👉 La explicación detallada de cada patrón y de cada principio SOLID
(problema que resuelve, solución aplicada, diagrama y referencia exacta al
código) está en [`docs/patterns/`](docs/patterns). El guion para la
sustentación oral está en
[`docs/presentation/guion-sustentacion.md`](docs/presentation/guion-sustentacion.md).

## 🏗 Arquitectura

```
Vista (Swing) → Controller → Service / Facade → Repository (DAO) → JDBC → MySQL
```

Los servicios dependen de interfaces (`interfaces/*Repository`,
`interfaces/*Service`), nunca de implementaciones concretas (Principio de
Inversión de Dependencias). La composición real (interfaz → implementación)
ocurre en un único lugar: [`app/Main.java`](src/main/java/com/hospital/app/Main.java).

## 📂 Estructura del proyecto

```
Diseño de Patrones/
├── docs/                     # Documentación de patrones, UML, BD y sustentación
├── database/                 # hospital.sql, inserts.sql, views.sql
├── src/main/java/com/hospital/
│   ├── app/                  # Main.java (composition root) + AppContext
│   ├── config/                # AppConfig (lectura de db.properties)
│   ├── singleton/              # DatabaseConnection (Singleton)
│   ├── model/                 # Entidades + enums
│   ├── interfaces/             # Contratos de Repository y Service (DIP)
│   ├── dao/                   # Implementaciones JDBC
│   ├── service/                # Lógica de negocio
│   ├── factory/                # Factory Method (creación de usuarios)
│   ├── facade/                 # Facade (registro de citas)
│   ├── strategy/                # Strategy (cálculo de costos por seguro)
│   ├── adapter/                 # Adapter (métodos de pago)
│   ├── observer/                # Observer (notificaciones de citas)
│   ├── controller/              # Glue Swing ↔ Service/Facade
│   ├── util/                   # Validaciones, hashing, notificaciones (ISP)
│   ├── exception/               # Jerarquía de excepciones de negocio
│   └── view/                   # Pantallas Swing (login, dashboard, y un módulo por entidad)
├── src/test/java/com/hospital/  # Pruebas JUnit 5 + Mockito
└── pom.xml
```

## 🧩 Patrones de diseño aplicados

| Patrón | Categoría | Dónde vive | Explicación |
|---|---|---|---|
| Singleton | Creacional | `singleton.DatabaseConnection` | [docs/patterns/singleton.md](docs/patterns/singleton.md) |
| Factory Method | Creacional | `factory.UsuarioFactory` + 4 subclases | [docs/patterns/factory-method.md](docs/patterns/factory-method.md) |
| Facade | Estructural | `facade.CitaFacade` | [docs/patterns/facade.md](docs/patterns/facade.md) |
| Adapter | Estructural | `adapter.PaymentProcessor` + 4 adaptadores | [docs/patterns/adapter.md](docs/patterns/adapter.md) |
| Strategy | Comportamiento | `strategy.CalculadoraCosto` + 4 estrategias | [docs/patterns/strategy.md](docs/patterns/strategy.md) |
| Observer | Comportamiento | `observer.CitaNotificador` + 3 observadores | [docs/patterns/observer.md](docs/patterns/observer.md) |

## 📚 Principios SOLID

Ver el detalle completo con ejemplos de código en
[`docs/patterns/solid.md`](docs/patterns/solid.md). Resumen:

- **SRP:** un DAO, un Service y un Controller por entidad.
- **OCP:** nuevos métodos de pago / tipos de seguro / roles de usuario no requieren modificar código existente.
- **LSP:** los 4 adaptadores de pago y las 4 estrategias de seguro son intercambiables.
- **ISP:** `NotificacionSender` expone un único método por canal (Email/SMS/WhatsApp).
- **DIP:** los servicios dependen de interfaces de repositorio, lo que permite probarlos con Mockito sin base de datos real.

## 🗄 Base de datos

Ejecutar en este orden contra un MySQL 8 local:

```bash
mysql -u root -p < database/hospital.sql
mysql -u root -p < database/inserts.sql
mysql -u root -p < database/views.sql
```

Luego copiar `src/main/resources/db.properties.example` a
`src/main/resources/db.properties` y completar tu usuario/contraseña real
de MySQL (este archivo está en `.gitignore`, no se sube al repositorio).

Usuarios de prueba (`inserts.sql`), todos con contraseña **`Hospital123`**:

| Username | Rol |
|---|---|
| `admin` | ADMINISTRADOR |
| `cramirez` | DOCTOR |
| `lfernandez` | DOCTOR |
| `rdiaz` | RECEPCIONISTA |

## ⚙ Requisitos e instalación

- Java JDK 21
- MySQL Server 8 (o compatible)
- Maven (IntelliJ IDEA Community trae uno embebido si no lo tienes instalado aparte)

```bash
mvn clean install
mvn test
mvn exec:java
```

O ejecutar directamente `com.hospital.app.Main` desde el IDE.

## 🧪 Testing

Suite representativa con JUnit 5 + Mockito (30 pruebas) enfocada en
demostrar DIP (los repositorios se mockean, nunca se usa una implementación
JDBC real en los tests) y en verificar el comportamiento de los patrones
Facade, Strategy y Adapter:

```bash
mvn test
```

- `service/PacienteServiceTest`, `service/PagoServiceTest`, `service/UsuarioServiceTest`
- `facade/CitaFacadeTest` (verifica el orden de orquestación con `Mockito.inOrder`)
- `strategy/CalculadoraCostoTest` (parametrizado, un caso por tipo de seguro)
- `adapter/PaymentAdapterTest` (un caso por pasarela de pago)
- `factory/UsuarioFactoryTest`

## 📊 Documentación adicional

- [`docs/uml/`](docs/uml) — casos de uso, clases, secuencia (registrar cita, registrar pago) y componentes, en Mermaid.
- [`docs/database/modelo-er.md`](docs/database/modelo-er.md) — modelo entidad-relación.
- [`docs/presentation/guion-sustentacion.md`](docs/presentation/guion-sustentacion.md) — guion para la exposición oral.
