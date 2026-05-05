package components;

import bus.EventBus;
import events.BandaTocandoEvent;

public class SistemaDeHumo {

    private static final String CANCION_ESPECIAL = "Through the Fire and Flames";

    public SistemaDeHumo(EventBus eventBus) {
        eventBus.suscribir(BandaTocandoEvent.class, this::activarSiEsCancionEspecial);
    }

    private void activarSiEsCancionEspecial(BandaTocandoEvent event) {
        if (event.getNombreCancion().equalsIgnoreCase(CANCION_ESPECIAL)) {
            System.out.println("[SISTEMA DE HUMO] Canción épica detectada. Activando humo escénico.");
        }
    }
}