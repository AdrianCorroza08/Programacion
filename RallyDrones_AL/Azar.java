/** Clase de utilidad. No es necesario modificarla. */
public class Azar {
    public static final int CARAS = 6;

    private Azar() { }

    /** Devuelve un entero entre min y max, ambos incluidos. */
    public static int generar(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    /** Genera un número entre 1 y CARAS. */
    public static int generar() {
        return generar(1, CARAS);
    }
}
