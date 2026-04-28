package components;

import bus.EventBus;
import events.BandaTocandoEvent;

public class SistemaDeHumo {

    public SistemaDeHumo(EventBus eventBus) {
        eventBus.suscribir(BandaTocandoEvent.class, this::activarHumo);
    }

    private void activarHumo(BandaTocandoEvent event) {
        if (event.getNombreCancion().equalsIgnoreCase("Through the Fire and Flames")) {
            System.out.println("[SISTEMA DE HUMO] Canción épica detectada. Activando humo escénico.");
        }
    }
}