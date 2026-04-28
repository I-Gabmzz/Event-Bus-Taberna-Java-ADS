package components;

import bus.EventBus;
import events.ComidaPreparadaEvent;
import events.PedidoRealizadoEvent;

import java.util.List;

public class Cocina {

    private final EventBus eventBus;
    private final List<String> comidas = List.of("hamburguesa", "pizza", "tacos", "papas");

    public Cocina(EventBus eventBus) {
        this.eventBus = eventBus;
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
        try {
            System.out.println("[COCINA] Preparando comida: " + plato);
            Thread.sleep(5000);
            eventBus.publicar(new ComidaPreparadaEvent(pedidoId, plato));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}