/** Dos motores y un único impulso de emergencia. */
public class Equipo implements Imprimible {
    public static final int MIN_IMPULSO = 15;
    public static final int MAX_IMPULSO = 25;
    private Motor motor1;
    private Motor motor2;
    private Motor motorActivo;
    private boolean impulsoDisponible;

    public Equipo(Motor motor1, Motor motor2) {
        this.motor1 = motorValido(motor1);
        this.motor2 = motorValido(motor2);
        this.motorActivo = this.motor1;
        impulsoDisponible = true;
    }

    public Equipo(Motor motor1) {
        this.motor1 = motorValido(motor1);
        this.motor2 = new Motor();
        this.motorActivo = this.motor1;
        impulsoDisponible = true;
    }

    public Equipo() {
        motor1 = new Motor();
        motor2 = new Motor();
        this.motorActivo = this.motor1;
        impulsoDisponible = true;
    }

    private Motor motorValido(Motor motor) {
        if (motor == null) {
            return new Motor();
        }
        return motor;
    }

    public Motor cambiarMotor() {
        if (motorActivo == motor1){
            motorActivo = motor2;
        }else{
            motorActivo = motor1;
            
        }
        return motorActivo;
    }

    public int consumirImpulso() {
        if (impulsoDisponible == true){
            impulsoDisponible = false;
            return Azar.generar(MIN_IMPULSO, MAX_IMPULSO);
        }else {
            return 0;
        }
    }

    public Motor getMotor1() { return motor1; }
    public Motor getMotor2() { return motor2; }
    public Motor getMotorActivo() { return motorActivo; }
    public boolean tieneImpulso() { return impulsoDisponible; }

    public void setMotor1(Motor motor1) {
        boolean eraActivo = (motorActivo == this.motor1);
        this.motor1 = motorValido(motor1);
        if (eraActivo){
        motorActivo = this.motor1;
    }
    }

    public void setMotor2(Motor motor2) {
        boolean eraActivo = (motorActivo == this.motor2);
        this.motor2 = motorValido(motor2);
        if (eraActivo){
        motorActivo = this.motor2;
    }
    }

    private String describir(Motor motor) {
        String marca = motor == motorActivo ? "*" : "";
        return marca + motor.getNombre() + " (" + motor.getAvanceBase() + ")";
    }

    @Override
    public void mostrarEstado() {
        System.out.println("    Equipo: " + describir(motor1) + " / "
                + describir(motor2) + " | Impulso: " + (impulsoDisponible ? "Sí" : "No"));
    }
}
