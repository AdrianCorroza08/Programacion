/** Motor con un avance base expresado en metros. */
public class Motor {
    public static final int MIN_AVANCE = 5;
    public static final int MAX_AVANCE = 30;
    private static final int AVANCE_DEFECTO = 10;
    private String nombre;
    private int avanceBase;

    public Motor() {
        nombre = "";
        avanceBase = 0;
    }

    public Motor(String nombre, int avanceBase) {
        this.nombre = nombre;
        this.avanceBase = avanceBase;
    }

    private boolean esAvanceValido(int avance) {
        return avance >= MIN_AVANCE && avance <= MAX_AVANCE;
    }

    public int calcularAvance() {
        int numero = Azar.generar(avanceBase, MAX_AVANCE);
        return numero;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getAvanceBase() { return avanceBase; }
    public void setAvanceBase(int avanceBase) {
        if (esAvanceValido(avanceBase)) {
            this.avanceBase = avanceBase;
        }
    }
}
