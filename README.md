# Event Bus - La Taberna del Bus de Eventos

Implementación en Java del patrón arquitectónico **Publisher/Subscriber** mediante un **Event Bus**, aplicado al escenario de una taberna universitaria llamada **El Gólem Alquímico**.

El propósito del proyecto es demostrar cómo distintos componentes de un sistema pueden comunicarse mediante eventos, sin depender directamente unos de otros. De esta manera, el sistema mantiene una arquitectura desacoplada, extensible y más fácil de mantener.

---

## Descripción general

En la taberna ocurren varias acciones al mismo tiempo:

- Los clientes realizan pedidos.
- La barra prepara bebidas.
- La cocina prepara comida.
- La banda toca canciones.
- El sistema de sonido ajusta el ecualizador.
- El panel LED muestra notificaciones.
- El sistema de humo se activa cuando detecta una canción especial.

Para evitar que los componentes estén conectados directamente entre sí, toda la comunicación se realiza a través de un `EventBus`.

En lugar de que una clase llame directamente a otra, los componentes publican eventos y otros componentes se suscriben a los eventos que necesitan escuchar.

---

## Requisitos para ejecutar el proyecto

Para ejecutar el proyecto se necesita tener instalado:

- Java Development Kit, versión 17 o superior.
- Un editor o IDE compatible con Java.

También puede ejecutarse desde terminal usando `javac` y `java`.

---

## Forma fácil de ejecución usando IDE

Esta es la forma recomendada si se desea ejecutar el proyecto de manera sencilla.

### Opción con IntelliJ IDEA, Eclipse, NetBeans o Visual Studio Code

1. Descargar o clonar el repositorio.
2. Abrir el proyecto en el IDE.
3. Verificar que la carpeta `src` esté marcada como carpeta de código fuente.
4. Abrir el archivo:

```text
src/Main.java
```

5. Ejecutar el método `main`.

En IntelliJ IDEA, normalmente basta con abrir `Main.java` y presionar el botón de ejecución que aparece junto al método:

```java
public static void main(String[] args)
```

Esta opción no requiere escribir comandos manualmente, siempre que el IDE detecte correctamente el proyecto Java.

---

## Forma avanzada de ejecución usando terminal

Desde la raíz del proyecto, compilar con:

```bash
javac -d out src/Main.java src/bus/*.java src/components/*.java src/events/*.java
```

Después de compilar, ejecutar con:

```bash
java -cp out Main
```

---

## Patrón arquitectónico utilizado

El proyecto implementa el patrón **Publisher/Subscriber**.

Este patrón se basa en tres elementos principales:

### Publicadores

Son los componentes que generan eventos cuando ocurre una acción importante dentro del sistema.

Por ejemplo:

- `SistemaDePedidos` publica un `PedidoRealizadoEvent`.
- `Barra` publica un `BebidaServidaEvent`.
- `Cocina` publica un `ComidaPreparadaEvent`.
- `Banda` publica un `BandaTocandoEvent`.

### Suscriptores

Son los componentes que escuchan eventos específicos y reaccionan cuando estos ocurren.

Por ejemplo:

- `Barra` escucha pedidos realizados.
- `Cocina` escucha pedidos realizados.
- `PanelLED` escucha varios tipos de eventos.
- `SistemaDeSonido` escucha eventos de la banda.
- `SistemaDeHumo` escucha eventos de la banda.

### EventBus

Es el intermediario encargado de registrar suscriptores, recibir eventos publicados y enviarlos a los componentes correspondientes.

Gracias al `EventBus`, los componentes no necesitan conocerse directamente entre sí.

---

## Arquitectura general del sistema

```text
SistemaDePedidos
        │
        │ publica
        ▼
PedidoRealizadoEvent
        │
        ▼
┌──────────────────┐
│     EventBus     │
└──────────────────┘
   │        │       │
   ▼        ▼       ▼
 Barra    Cocina  PanelLED
   │        │
   │        │
   ▼        ▼
Bebida   Comida
Servida  Preparada
Event    Event
   │        │
   ▼        ▼
 PanelLED PanelLED


Banda
  │
  │ publica
  ▼
BandaTocandoEvent
        │
        ▼
┌──────────────────┐
│     EventBus     │
└──────────────────┘
   │          │            │
   ▼          ▼            ▼
PanelLED  SistemaDeSonido  SistemaDeHumo
```

---

## Eventos implementados

Los eventos representan acciones que ocurrieron dentro del sistema. Cada evento contiene únicamente la información necesaria para que los suscriptores puedan reaccionar.

Todos los eventos están implementados como clases inmutables, utilizando atributos `private final`, constructor y métodos `get`.

### PedidoRealizadoEvent

Representa un pedido realizado por una mesa.

Contiene:

- `mesaId`
- `pedidoId`
- `items`

Ejemplo de uso dentro del flujo:

```java
new PedidoRealizadoEvent(5, "pedido_123", List.of("cerveza", "hamburguesa"));
```

### BebidaServidaEvent

Representa una bebida preparada por la barra.

Contiene:

- `mesaId`
- `bebida`

### ComidaPreparadaEvent

Representa un platillo preparado por la cocina.

Contiene:

- `pedidoId`
- `plato`

### BandaTocandoEvent

Representa una canción tocada por la banda.

Contiene:

- `nombreBanda`
- `nombreCancion`
- `duracion`

---

## Componentes del sistema

### EventBus

Clase central del proyecto. Se encarga de administrar la comunicación entre publicadores y suscriptores.

Implementa los siguientes métodos:

- `suscribir()`
- `desuscribir()`
- `publicar()`

Además, utiliza estructuras seguras para concurrencia:

- `ConcurrentHashMap`
- `CopyOnWriteArrayList`

Esto permite que distintos componentes puedan publicar eventos desde diferentes hilos de forma más segura.

---

### EventSubscriber

Interfaz funcional utilizada para representar a los suscriptores del sistema.

Permite que los componentes puedan registrar métodos que reaccionen ante un tipo de evento específico.

---

### SistemaDePedidos

Es un publicador.

Su responsabilidad es registrar pedidos y publicar un `PedidoRealizadoEvent` cuando una mesa realiza un pedido.

No conoce directamente a `Barra`, `Cocina` ni `PanelLED`.

---

### Barra

Es suscriptor y publicador.

Se suscribe a `PedidoRealizadoEvent`.

Cuando detecta que el pedido contiene una bebida, simula su preparación durante 2 segundos y publica un `BebidaServidaEvent`.

---

### Cocina

Es suscriptor y publicador.

Se suscribe a `PedidoRealizadoEvent`.

Cuando detecta que el pedido contiene comida, simula su preparación durante 5 segundos y publica un `ComidaPreparadaEvent`.

---

### Banda

Es un publicador.

Publica eventos de tipo `BandaTocandoEvent` para indicar que una canción está siendo tocada.

La banda no conoce directamente al `SistemaDeSonido`, al `PanelLED` ni al `SistemaDeHumo`.

---

### SistemaDeSonido

Es un suscriptor.

Se suscribe a `BandaTocandoEvent` y reacciona ajustando el ecualizador para la canción que está tocando la banda.

---

### PanelLED

Es un suscriptor.

Se suscribe a distintos eventos para mostrar notificaciones en consola:

- `PedidoRealizadoEvent`
- `BebidaServidaEvent`
- `ComidaPreparadaEvent`
- `BandaTocandoEvent`

Esto permite visualizar el flujo del sistema de forma clara durante la ejecución.

---

### SistemaDeHumo

Es un suscriptor agregado para demostrar la extensibilidad del sistema.

Se suscribe a `BandaTocandoEvent` y solo se activa cuando la canción es:

```text
Through the Fire and Flames
```

Este componente demuestra que es posible agregar nueva funcionalidad sin modificar la clase `Banda`, el `EventBus` ni otros componentes existentes.

---

## Uso de multihilos

El proyecto utiliza `ScheduledExecutorService` para simular tareas asincrónicas y representar mejor el comportamiento de una taberna real.

Las tareas programadas son:

- La barra prepara una bebida después de 2 segundos.
- La cocina prepara comida después de 5 segundos.
- La banda puede publicar canciones con retrasos programados.

Esto permite que varias acciones ocurran en paralelo sin bloquear el flujo principal del programa.

Ejemplo del comportamiento esperado:

```text
0s  -> Se registra el pedido.
0s  -> Barra comienza a preparar la bebida.
0s  -> Cocina comienza a preparar la comida.
1s  -> La banda toca la primera canción.
2s  -> Barra publica que la bebida está lista.
3s  -> La banda toca la canción especial.
5s  -> Cocina publica que la comida está lista.
```

---

## Estructura del proyecto

```text
src/
├── Main.java
├── bus/
│   ├── EventBus.java
│   └── EventSubscriber.java
├── components/
│   ├── Banda.java
│   ├── Barra.java
│   ├── Cocina.java
│   ├── PanelLED.java
│   ├── SistemaDeHumo.java
│   ├── SistemaDePedidos.java
│   └── SistemaDeSonido.java
└── events/
    ├── BandaTocandoEvent.java
    ├── BebidaServidaEvent.java
    ├── ComidaPreparadaEvent.java
    └── PedidoRealizadoEvent.java
```

---

## Flujo esperado en consola

Al ejecutar el programa, se muestra una simulación parecida a la siguiente:

```text
╔════════════════════════════════════════════════════╗
║        LA TABERNA DEL BUS DE EVENTOS              ║
╚════════════════════════════════════════════════════╝

[MAIN] Inicializando componentes de la taberna
[MAIN] Suscriptores registrados correctamente en el EventBus.

────────────────────────────────────────────────────
1. Flujo de pedido
────────────────────────────────────────────────────
[SISTEMA DE PEDIDOS] Pedido registrado en Mesa 5
[BARRA] Pedido recibido. Preparando bebida: cerveza (2s)
[COCINA] Pedido recibido. Preparando comida: hamburguesa (5s)
[PANEL LED] Nuevo pedido en Mesa 5: [cerveza, hamburguesa]

────────────────────────────────────────────────────
2. Flujo musical en paralelo
────────────────────────────────────────────────────
[BANDA] Canción programada: El Algoritmo del Amor de Los Seguidores de Dijkstra en 1s
[BANDA] Canción programada: Through the Fire and Flames de DragonForce en 3s

[MAIN] La simulación continúa mientras Barra, Cocina y Banda trabajan en paralelo
[BANDA] Los Seguidores de Dijkstra está tocando: El Algoritmo del Amor
[SISTEMA DE SONIDO] Ajustando ecualizador para: El Algoritmo del Amor
[PANEL LED] Ahora toca Los Seguidores de Dijkstra con: El Algoritmo del Amor
[BARRA] Bebida lista: cerveza
[PANEL LED] Bebida servida en Mesa 5: cerveza
[BANDA] DragonForce está tocando: Through the Fire and Flames
[SISTEMA DE SONIDO] Ajustando ecualizador para: Through the Fire and Flames
[PANEL LED] Ahora toca DragonForce con: Through the Fire and Flames
[SISTEMA DE HUMO] Canción épica detectada. Activando humo escénico.
[COCINA] Plato listo: hamburguesa
[PANEL LED] Comida preparada para Pedido pedido_123: hamburguesa

╔════════════════════════════════════════════════════╗
║              SIMULACIÓN FINALIZADA                ║
╚════════════════════════════════════════════════════╝
```

---

## Cumplimiento de la actividad

El proyecto cumple con los criterios principales solicitados en la actividad.

### Funcionalidad correcta

El sistema se ejecuta sin errores y el flujo principal funciona correctamente:

```text
PedidoRealizadoEvent
        ↓
Barra y Cocina reaccionan
        ↓
BebidaServidaEvent y ComidaPreparadaEvent se publican
        ↓
PanelLED muestra las notificaciones correspondientes
```

Además, la banda publica `BandaTocandoEvent`, y este evento es recibido por `SistemaDeSonido`, `PanelLED` y `SistemaDeHumo`.

---

### Desacoplamiento y diseño

Los componentes no tienen referencias directas entre sí.

Por ejemplo:

- `SistemaDePedidos` no conoce a `Barra` ni a `Cocina`.
- `Barra` no conoce a `PanelLED`.
- `Cocina` no conoce a `PanelLED`.
- `Banda` no conoce a `SistemaDeSonido`, `PanelLED` ni `SistemaDeHumo`.
- `SistemaDeHumo` solo escucha eventos del `EventBus`.

Toda la comunicación ocurre mediante eventos publicados en el `EventBus`.

---

### Manejo de eventos

Los eventos están definidos como clases inmutables y contienen la información relevante para cada acción.

El `EventBus` permite:

- Suscribir componentes a eventos específicos.
- Desuscribir componentes.
- Publicar eventos.
- Notificar a múltiples suscriptores.
- Filtrar eventos por tipo.

---

### Extensibilidad

El sistema demuestra extensibilidad mediante el componente `SistemaDeHumo`.

Este componente se agregó como nuevo suscriptor de `BandaTocandoEvent` y se activa únicamente bajo una condición específica:

```java
if (event.getNombreCancion().equalsIgnoreCase("Through the Fire and Flames")) {
    System.out.println("[SISTEMA DE HUMO] Canción épica detectada. Activando humo escénico.");
}
```

La adición de este componente no requiere modificar `Banda`, `EventBus`, `SistemaDeSonido` ni `PanelLED`.

---

## Conclusión

Este proyecto demuestra el uso del patrón arquitectónico **Publisher/Subscriber** mediante un `EventBus` implementado en Java.

La solución permite que los componentes de la taberna se comuniquen de forma desacoplada mediante eventos, evitando dependencias directas entre clases. Además, el uso de multihilos permite representar acciones concurrentes, como la preparación de bebidas, la preparación de comida y la ejecución musical de la banda.

Gracias a esta arquitectura, el sistema puede extenderse fácilmente agregando nuevos suscriptores sin afectar el funcionamiento de los componentes existentes.

---

## Autor

Angel Gabriel Manjarrez Moreno (1197503)
