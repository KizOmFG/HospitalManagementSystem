# Principios SOLID aplicados

Este documento es la referencia central para el criterio "Aplicacion de
principios SOLID" (7 pts) de la rubrica: para cada principio se explica el
problema que resolvia (como se haria "mal"), la solucion aplicada y donde
mirar en el codigo.

## S — Single Responsibility Principle (SRP)

**Problema que resuelve:** si una sola clase mezclara acceso a datos,
reglas de negocio y logica de interfaz grafica, cualquier cambio (por
ejemplo, cambiar de MySQL a otra base de datos) obligaria a tocar la misma
clase que dibuja botones en Swing.

**Como se aplica:** cada entidad tiene 4 clases con una responsabilidad
unica:

| Capa | Responsabilidad unica | Ejemplo |
|---|---|---|
| `model` | Representar el estado de la entidad | [`Paciente.java`](../../src/main/java/com/hospital/model/Paciente.java) |
| `dao` | Traducir SQL <-> objetos Java | [`PacienteDAOImpl.java`](../../src/main/java/com/hospital/dao/PacienteDAOImpl.java) |
| `service` | Reglas de negocio y validaciones | [`PacienteServiceImpl.java`](../../src/main/java/com/hospital/service/PacienteServiceImpl.java) |
| `controller` | Traducir eventos de la vista en llamadas al servicio | [`PacienteController.java`](../../src/main/java/com/hospital/controller/PacienteController.java) |

`AuditoriaServiceImpl` es otro ejemplo: su unica responsabilidad es
registrar/leer eventos de auditoria; ningun otro servicio duplica esa
logica, solo la invoca (ver `UsuarioServiceImpl.login`).

## O — Open/Closed Principle (OCP)

**Problema que resuelve:** con un `switch`/`if-else` sobre el tipo de
seguro o el metodo de pago dentro de `PagoServiceImpl`, cada nuevo metodo de
pago (por ejemplo, una billetera digital nueva) obligaria a modificar esa
clase ya probada, con riesgo de romper los casos existentes.

**Como se aplica:**
- Nuevos metodos de pago = una nueva clase `*PaymentAdapter` +
  una entrada en [`PaymentProcessorFactory`](../../src/main/java/com/hospital/adapter/PaymentProcessorFactory.java);
  `PagoServiceImpl` no cambia.
- Nuevos tipos de seguro = una nueva clase `*Strategy` + una entrada en
  [`CalculadoraCosto`](../../src/main/java/com/hospital/strategy/CalculadoraCosto.java).
- Nuevos roles de usuario = una nueva subclase de `UsuarioFactory` + una
  entrada en [`FactoryProvider`](../../src/main/java/com/hospital/factory/FactoryProvider.java).

En los tres casos, la clase que "usa" la extension permanece cerrada a
modificacion pero el sistema queda abierto a nuevas variantes.

## L — Liskov Substitution Principle (LSP)

**Problema que resuelve:** si `PagoServiceImpl` tuviera codigo especial
para "si es Visa, haz X; si es Yape, haz Y", los adaptadores no serian
verdaderamente sustituibles: cambiar de uno a otro rompería el
comportamiento esperado por quien los usa.

**Como se aplica:** las 4 clases de
[`adapter`](../../src/main/java/com/hospital/adapter) (`VisaPaymentAdapter`,
`MastercardPaymentAdapter`, `YapePaymentAdapter`, `PlinPaymentAdapter`)
implementan `PaymentProcessor` y son 100% intercambiables: `PagoServiceImpl`
llama siempre a `procesador.procesarPago(monto, referencia)` sin conocer
cual implementacion recibio. Lo mismo ocurre con las 4 estrategias de
`strategy` frente a `CalculoCostoStrategy`, y con los 3 observadores de
`observer` frente a `CitaObserver`.

## I — Interface Segregation Principle (ISP)

**Problema que resuelve:** una interfaz `Notificador` "gorda" con metodos
`enviarEmail(...)`, `enviarSms(...)`, `enviarWhatsApp(...)`,
`adjuntarArchivo(...)` obligaria a un canal SMS a implementar (o lanzar
`UnsupportedOperationException` en) metodos que no le aplican, como adjuntar
archivos.

**Como se aplica:**
[`NotificacionSender`](../../src/main/java/com/hospital/util/notificacion/NotificacionSender.java)
declara un unico metodo (`enviar(destinatario, mensaje)`). Cada canal
(`EmailNotificacionSender`, `SmsNotificacionSender`,
`WhatsAppNotificacionSender`) implementa exactamente eso, sin metodos de
mas. Los observadores de citas (`PacienteObserver`, `DoctorObserver`,
`RecepcionistaObserver`) reciben un `NotificacionSender` por constructor y
no conocen el canal concreto.

## D — Dependency Inversion Principle (DIP)

**Problema que resuelve:** si `PacienteServiceImpl` dependiera directamente
de `PacienteDAOImpl` (una clase concreta con JDBC), no se podria probar el
servicio sin una base de datos real, y cambiar el motor de persistencia
implicaria reescribir el servicio.

**Como se aplica:** todo servicio recibe por constructor una interfaz del
paquete [`interfaces`](../../src/main/java/com/hospital/interfaces) (p.ej.
`PacienteRepository`), nunca una clase `*DAOImpl`. La composicion real
(interfaz -> implementacion JDBC) ocurre en un unico lugar:
[`Main.java`](../../src/main/java/com/hospital/app/Main.java) (composition
root). Esto es exactamente lo que permite que
[`PacienteServiceTest`](../../src/test/java/com/hospital/service/PacienteServiceTest.java)
y el resto de la suite de pruebas usen `Mockito.mock(PacienteRepository.class)`
en lugar de una base de datos real.

## Antes vs. despues (comparacion pedida por la rubrica)

Un enfoque inicial "sin patrones ni SOLID" habria sido: una sola clase
`PacienteWindow extends JFrame` que abre la conexion JDBC en el
`actionPerformed` del boton "Guardar", arma el SQL con concatenacion de
strings, valida los campos ahi mismo y muestra el `JOptionPane`. Esa clase
seria imposible de probar sin una base de datos, cualquier cambio de regla
de negocio tocaria codigo de UI, y agregar un metodo de pago o un tipo de
seguro implicaria editar un `if` cada vez mas largo. La arquitectura en
capas + los 6 patrones documentados en esta carpeta son la solucion a esos
problemas concretos, no una capa decorativa.
