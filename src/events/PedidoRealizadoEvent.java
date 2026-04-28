package events;

import java.util.List;

public final class PedidoRealizadoEvent {

    private final int mesaId;
    private final String pedidoId;
    private final List<String> items;

    public PedidoRealizadoEvent(int mesaId, String pedidoId, List<String> items) {
        this.mesaId = mesaId;
        this.pedidoId = pedidoId;
        this.items = List.copyOf(items);
    }

    public int getMesaId() {
        return mesaId;
    }

    public String getPedidoId() {
        return pedidoId;
    }

    public List<String> getItems() {
        return items;
    }
}