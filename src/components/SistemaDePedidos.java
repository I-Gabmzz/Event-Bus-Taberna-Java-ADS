package components;

import bus.EventBus;
import events.PedidoRealizadoEvent;

import java.util.List;

public class SistemaDePedidos {

    private final EventBus eventBus;

    public SistemaDePedidos(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public void realizarPedido(int mesaId, String pedidoId, List<String> items) {
        System.out.println("[SISTEMA DE PEDIDOS] Pedido registrado en Mesa " + mesaId);
        eventBus.publicar(new PedidoRealizadoEvent(mesaId, pedidoId, items));
    }
}