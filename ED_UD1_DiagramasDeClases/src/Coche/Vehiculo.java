package Coche;

public abstract class Vehiculo implements Matriculable {
    private final String matricula;
    private int velocidad;

    public Vehiculo(String matricula) {
        this.matricula = matricula;
    }

    public abstract double calcularCosteKm();

    @Override
    public String getMatricula() { return matricula; }
}
