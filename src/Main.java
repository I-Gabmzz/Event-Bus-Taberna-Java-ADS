import bus.EventBus;
import components.*;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EventBus eventBus = new EventBus();

        SistemaDePedidos sistemaDePedidos = new SistemaDePedidos(eventBus);
        Barra barra = new Barra(eventBus);
        Cocina cocina = new Cocina(eventBus);
        Banda banda = new Banda(eventBus);
        SistemaDeSonido sistemaDeSonido = new SistemaDeSonido(eventBus);
        PanelLED panelLED = new PanelLED(eventBus);

        // Nuevo suscriptor agregado sin modificar Banda, EventBus ni otros componentes.
        SistemaDeHumo sistemaDeHumo = new SistemaDeHumo(eventBus);

        System.out.println("========================================");
        System.out.println(" LA TABERNA DEL BUS DE EVENTOS");
        System.out.println("========================================\n");

        sistemaDePedidos.realizarPedido(
                5,
                "pedido_123",
                List.of("cerveza", "hamburguesa")
        );

        System.out.println();

        banda.tocarCancion(
                "Los Seguidores de Dijkstra",
                "El Algoritmo del Amor",
                180,
                1
        );

        banda.tocarCancion(
                "DragonForce",
                "Through the Fire and Flames",
                420,
                3
        );

        System.out.println("\n========================================");
        System.out.println(" FIN DE LA SIMULACIÓN");
        System.out.println("========================================");
    }
}