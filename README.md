# 🍺 La Taberna del Bus de Eventos

## 📌 Descripción

Este proyecto implementa en Java el patrón arquitectónico **Publisher/Subscriber** utilizando un **Event Bus**, simulando el funcionamiento de una taberna universitaria donde múltiples componentes interactúan de manera desacoplada.

El sistema permite la comunicación entre módulos sin dependencias directas, utilizando eventos como mecanismo principal de interacción.

---

## 🧠 Arquitectura

El sistema está basado en **Event-Driven Architecture (EDA)**, donde:

- Los **publishers** generan eventos
- El **EventBus** distribuye los eventos
- Los **subscribers** reaccionan a los eventos

Esto permite un diseño **modular, escalable y desacoplado**.

---

## ⚙️ Componentes del sistema

- 🧾 `SistemaDePedidos` → Publica pedidos
- 🍹 `Barra` → Prepara bebidas
- 🍔 `Cocina` → Prepara comida
- 🎸 `Banda` → Publica eventos musicales
- 🔊 `SistemaDeSonido` → Ajusta audio
- 📟 `PanelLED` → Muestra notificaciones
- 💨 `SistemaDeHumo` → Se activa en eventos especiales

---

## 🔄 Flujo de eventos

1. Se realiza un pedido → `PedidoRealizadoEvent`
2. Barra y Cocina reaccionan
3. Barra → `BebidaServidaEvent` (2s)
4. Cocina → `ComidaPreparadaEvent` (5s)
5. PanelLED muestra resultados
6. Banda publica → `BandaTocandoEvent`
7. SistemaDeSonido y PanelLED reaccionan
8. SistemaDeHumo se activa en canción específica

---

## 🚀 Ejecución

### Compilar:

```bash
javac -d out src/Main.java src/bus/*.java src/events/*.java src/components/*.java
