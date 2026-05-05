import bus.EventBus;
import components.*;

import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        imprimirEncabezado();

        EventBus eventBus = new EventBus();

        System.out.println("[MAIN] Inicializando componentes de la taberna");
        SistemaDePedidos sistemaDePedidos = new SistemaDePedidos(eventBus);
        Barra barra = new Barra(eventBus);
        Cocina cocina = new Cocina(eventBus);
        Banda banda = new Banda(eventBus);
        SistemaDeSonido sistemaDeSonido = new SistemaDeSonido(eventBus);
        PanelLED panelLED = new PanelLED(eventBus);
        SistemaDeHumo sistemaDeHumo = new SistemaDeHumo(eventBus);

        System.out.println("[MAIN] Suscriptores registrados correctamente en el EventBus.\n");

        imprimirSeccion("1. Flujo de pedido");
        sistemaDePedidos.realizarPedido(
                5,
                "pedido_123",
                List.of("cerveza", "hamburguesa")
        );

        imprimirSeccion("2. Flujo musical en paralelo");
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

        System.out.println("\n[MAIN] La simulación continúa mientras Barra, Cocina y Banda trabajan en paralelo");
        Thread.sleep(7000);

        barra.cerrar();
        cocina.cerrar();
        banda.cerrar();

        imprimirFinal();
    }

    private static void imprimirEncabezado() {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║        LA TABERNA DEL BUS DE EVENTOS               ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }

    private static void imprimirSeccion(String titulo) {
        System.out.println();
        System.out.println("────────────────────────────────────────────────────");
        System.out.println(titulo);
        System.out.println("────────────────────────────────────────────────────");
    }

    private static void imprimirFinal() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║              SIMULACIÓN FINALIZADA                 ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }
}