/** Participante de la carrera. */
public class Dron implements Imprimible {
    public static final int META = 150;
    public static final int ALCANCE_REBUFO = 20;
    public static final int EXTRA_REBUFO = 10;
    private static int totalDrones = 0;
    private String nombre;
    private int distancia;
    private Equipo equipo;

    public Dron(String nombre, int distancia, Equipo equipo) {
        this.nombre = nombre;
        setDistancia(distancia);
        setEquipo(equipo);
        totalDrones++;
    }

    public Dron(String nombre, int distancia) {
        this(nombre, distancia, new Equipo());
    }

    public Dron(String nombre, int distancia, Motor motor1, Motor motor2) {
        this(nombre, distancia, new Equipo(motor1, motor2));
    }

    public void sumarDistancia(int metros) {
        if (metros >= 0){
            distancia += metros;
        }
    }

    public boolean haLlegado() {
        if (distancia >= META){
            return true;
        }else{
            return false;
        }
    }

    public void avanzar() {
        Motor motor = equipo.getMotorActivo();
        int metros = motor.calcularAvance();
        sumarDistancia(metros);
        System.out.println(nombre + " avanza con " + motor.getNombre() + " (" + metros + " m). Distancia: " + distancia + " m.");
    }

    public void avanzar(Dron rival) {
        // TODO 3.3
    }

    public void cambiarMotor() {
        // TODO 3.4
    }

    public void usarImpulso() {
        // TODO 3.4
    }

    // TODO 3.5: añade la anotación correspondiente y completa el método.
    public void mostrarEstado() {
        // TODO 3.5
    }

    public static int getTotalDrones() { return totalDrones; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getDistancia() { return distancia; }
    public void setDistancia(int distancia) {
        this.distancia = distancia < 0 ? 0 : distancia;
    }
    public Equipo getEquipo() { return equipo; }
    public void setEquipo(Equipo equipo) {
        this.equipo = equipo == null ? new Equipo() : equipo;
    }
}
