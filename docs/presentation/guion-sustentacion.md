# Guion de Sustentacion

Guion breve para la exposicion oral: un parrafo por patron y por principio
SOLID, con el "problema -> solucion -> donde mirar" que pide el criterio de
"Presentacion y Explicacion" de la rubrica.

## Apertura (30 seg)

"Este es un Sistema de Gestion Hospitalaria en Java Swing + JDBC + MySQL,
organizado en capas (Vista -> Controller -> Service/Facade -> Repository ->
JDBC). El objetivo del proyecto no era solo que funcione, sino demostrar
SOLID y 6 patrones de diseno (2 creacionales, 2 estructurales, 2 de
comportamiento) resolviendo problemas reales del dominio hospitalario."

## Patrones (1-2 min cada uno)

1. **Singleton** — "Necesitaba un unico punto de acceso a la conexion
   MySQL para que ningun DAO abra conexiones por su cuenta.
   `DatabaseConnection` es un enum de un solo valor; la JVM garantiza que se
   instancia una unica vez." → `singleton/DatabaseConnection.java`

2. **Factory Method** — "Existen 4 tipos de usuario con reglas de creacion
   propias. `UsuarioFactory` define el metodo plantilla y 4 subclases
   deciden el rol. Agregar un rol nuevo no toca `UsuarioServiceImpl`."
   → `factory/UsuarioFactory.java`, `factory/FactoryProvider.java`

3. **Facade** — "Registrar una cita implica 6 pasos coordinados. En vez de
   que la vista los orqueste, `CitaFacade` los encapsula en un solo
   metodo." → `facade/CitaFacade.java` (mostrar el diagrama de secuencia)

4. **Adapter** — "Cuatro pasarelas de pago (Visa, Mastercard, Yape, Plin)
   con SDKs simulados e incompatibles entre si. Cuatro adaptadores los
   traducen a una interfaz comun `PaymentProcessor`." →
   `adapter/PaymentProcessor.java` + `adapter/*PaymentAdapter.java`

5. **Strategy** — "El costo de una atencion cambia segun el seguro del
   paciente. Cada regla vive en su propia clase; `CalculadoraCosto` delega
   sin un `if` gigante." → `strategy/CalculadoraCosto.java`

6. **Observer** — "Cuando se registra una cita, paciente, medico y
   recepcion deben enterarse. `CitaNotificador` mantiene la lista de
   observadores y los notifica automaticamente al final del flujo de
   `CitaFacade`." → `observer/CitaNotificador.java`

## SOLID (30 seg cada uno — ver detalle completo en `docs/patterns/solid.md`)

- **SRP:** una clase, una responsabilidad — DAO/Service/Controller separados por entidad.
- **OCP:** nuevos metodos de pago/seguros/roles = clases nuevas, cero ediciones a las clases existentes.
- **LSP:** los 4 adaptadores de pago y las 4 estrategias de seguro son 100% intercambiables.
- **ISP:** `NotificacionSender` tiene un solo metodo; ningun canal implementa algo que no usa.
- **DIP:** los servicios dependen de interfaces (`interfaces/*Repository`), nunca de un DAO concreto — por eso se pueden probar con Mockito sin base de datos real.

## Cierre — Antes vs. despues

"Sin esta arquitectura, el equivalente habria sido una sola clase Swing con
SQL embebido, un `if` por metodo de pago y otro por tipo de seguro, e
imposible de probar sin una base de datos. La separacion en capas + estos 6
patrones es la respuesta concreta a esos problemas, no una capa
decorativa. La suite de 30 pruebas en `src/test/java` (JUnit 5 + Mockito)
son la evidencia de que esta separacion realmente permite probar la logica
de negocio en aislamiento."
