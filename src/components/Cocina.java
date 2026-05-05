package components;

import bus.EventBus;
import events.ComidaPreparadaEvent;
import events.PedidoRealizadoEvent;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Cocina {

    private final EventBus eventBus;
    private final ScheduledExecutorService executor;
    private final List<String> comidas = List.of("hamburguesa", "pizza", "tacos", "papas");

    public Cocina(EventBus eventBus) {
        this.eventBus = eventBus;
        this.executor = Executors.newSingleThreadScheduledExecutor();
        this.eventBus.suscribir(PedidoRealizadoEvent.class, this::atenderPedido);
    }

    private void atenderPedido(PedidoRealizadoEvent event) {
        for (String item : event.getItems()) {
            if (comidas.contains(item.toLowerCase())) {
                prepararComida(event.getPedidoId(), item);
            }
        }
    }

    private void prepararComida(String pedidoId, String plato) {
        System.out.println("[COCINA] Pedido recibido. Preparando comida: " + plato + " (5s)");

        executor.schedule(() -> {
            System.out.println("[COCINA] Plato listo: " + plato);
            eventBus.publicar(new ComidaPreparadaEvent(pedidoId, plato));
        }, 5, TimeUnit.SECONDS);
    }

    public void cerrar() {
        executor.shutdown();
    }
}