package components;

import bus.EventBus;
import events.BebidaServidaEvent;
import events.PedidoRealizadoEvent;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Barra {

    private final EventBus eventBus;
    private final ScheduledExecutorService executor;
    private final List<String> bebidas = List.of("cerveza", "agua", "refresco", "café", "cafe");

    public Barra(EventBus eventBus) {
        this.eventBus = eventBus;
        this.executor = Executors.newSingleThreadScheduledExecutor();
        this.eventBus.suscribir(PedidoRealizadoEvent.class, this::atenderPedido);
    }

    private void atenderPedido(PedidoRealizadoEvent event) {
        for (String item : event.getItems()) {
            if (bebidas.contains(item.toLowerCase())) {
                prepararBebida(event.getMesaId(), item);
            }
        }
    }

    private void prepararBebida(int mesaId, String bebida) {
        System.out.println("[BARRA] Pedido recibido. Preparando bebida: " + bebida + " (2s)");

        executor.schedule(() -> {
            System.out.println("[BARRA] Bebida lista: " + bebida);
            eventBus.publicar(new BebidaServidaEvent(mesaId, bebida));
        }, 2, TimeUnit.SECONDS);
    }

    public void cerrar() {
        executor.shutdown();
    }
}