package components;

import bus.EventBus;
import events.BebidaServidaEvent;
import events.PedidoRealizadoEvent;

import java.util.List;

public class Barra {

    private final EventBus eventBus;
    private final List<String> bebidas = List.of("cerveza", "agua", "refresco", "café");

    public Barra(EventBus eventBus) {
        this.eventBus = eventBus;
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
        try {
            System.out.println("[BARRA] Preparando bebida: " + bebida);
            Thread.sleep(2000);
            eventBus.publicar(new BebidaServidaEvent(mesaId, bebida));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}