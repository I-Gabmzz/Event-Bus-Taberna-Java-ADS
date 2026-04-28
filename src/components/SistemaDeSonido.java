package components;

import bus.EventBus;
import events.BandaTocandoEvent;

public class SistemaDeSonido {

    public SistemaDeSonido(EventBus eventBus) {
        eventBus.suscribir(BandaTocandoEvent.class, this::ajustarSonido);
    }

    private void ajustarSonido(BandaTocandoEvent event) {
        System.out.println("[SISTEMA DE SONIDO] Ajustando ecualizador para: "
                + event.getNombreCancion());
    }
}