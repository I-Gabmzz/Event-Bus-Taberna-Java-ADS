package components;

import bus.EventBus;
import events.BandaTocandoEvent;
import events.BebidaServidaEvent;
import events.ComidaPreparadaEvent;
import events.PedidoRealizadoEvent;

public class PanelLED {

    public PanelLED(EventBus eventBus) {
        eventBus.suscribir(PedidoRealizadoEvent.class, this::mostrarPedido);
        eventBus.suscribir(BebidaServidaEvent.class, this::mostrarBebida);
        eventBus.suscribir(ComidaPreparadaEvent.class, this::mostrarComida);
        eventBus.suscribir(BandaTocandoEvent.class, this::mostrarBanda);
    }

    private void mostrarPedido(PedidoRealizadoEvent event) {
        System.out.println("[PANEL LED] Nuevo pedido en Mesa " + event.getMesaId()
                + ": " + event.getItems());
    }

    private void mostrarBebida(BebidaServidaEvent event) {
        System.out.println("[PANEL LED] Bebida servida en Mesa "
                + event.getMesaId() + ": " + event.getBebida());
    }

    private void mostrarComida(ComidaPreparadaEvent event) {
        System.out.println("[PANEL LED] Comida preparada para Pedido "
                + event.getPedidoId() + ": " + event.getPlato());
    }

    private void mostrarBanda(BandaTocandoEvent event) {
        System.out.println("[PANEL LED] Ahora toca " + event.getNombreBanda()
                + " con: " + event.getNombreCancion());
    }
}