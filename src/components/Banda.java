package components;

import bus.EventBus;
import events.BandaTocandoEvent;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Banda {

    private final EventBus eventBus;
    private final ScheduledExecutorService executor;

    public Banda(EventBus eventBus) {
        this.eventBus = eventBus;
        this.executor = Executors.newSingleThreadScheduledExecutor();
    }

    public void tocarCancion(String nombreBanda, String nombreCancion, int duracion) {
        tocarCancion(nombreBanda, nombreCancion, duracion, 0);
    }

    public void tocarCancion(String nombreBanda, String nombreCancion, int duracion, int retrasoSegundos) {
        System.out.println("[BANDA] Canción programada: " + nombreCancion
                + " de " + nombreBanda
                + " en " + retrasoSegundos + "s");

        executor.schedule(() -> {
            System.out.println("[BANDA] " + nombreBanda + " está tocando: " + nombreCancion);
            eventBus.publicar(new BandaTocandoEvent(nombreBanda, nombreCancion, duracion));
        }, retrasoSegundos, TimeUnit.SECONDS);
    }

    public void cerrar() {
        executor.shutdown();
    }
}