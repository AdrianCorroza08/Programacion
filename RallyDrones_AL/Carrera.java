import java.util.Scanner;

/** Simula una carrera por rondas. */
public class Carrera {
    public static final int DESVENTAJA_IMPULSO = 25;

    private static void jugarTurno(Dron dron, Dron rival) {
        // TODO 4.1
    }

    public static void main(String[] args) {
        // TODO 4.2 - TODO 1
        Motor eco = null; Motor turbo = null; Motor ion = null; Motor vector = null;
        // TODO 4.2 - TODO 2
        Equipo equipoAtlas = null; Equipo equipoNova = null;
        // TODO 4.2 - TODO 3
        Dron atlas = null; Dron nova = null;
        System.out.println("==========================================");
        System.out.println("              RALLY DE DRONES");
        System.out.println("==========================================");
        System.out.println("Meta: " + Dron.META + " m");
        // TODO 4.2 - TODO 4
        System.out.println("Drones inscritos: 0");
        System.out.println(atlas.getNombre() + " vs " + nova.getNombre());
        Scanner teclado = new Scanner(System.in);
        System.out.println("Pulsa Intro para comenzar...");
        teclado.nextLine();
        int ronda = 0;
        // TODO 4.2 - TODO 5
        while (ronda < 0) { // Condición provisional
            // TODO 4.2 - TODO 6
            if (!atlas.haLlegado() && !nova.haLlegado()) {
                System.out.println("Pulsa Intro para continuar...");
                teclado.nextLine();
            }
        }
        System.out.println("\n==========================================");
        // TODO 4.2 - TODO 7
        System.out.println("==========================================");
    }
}
