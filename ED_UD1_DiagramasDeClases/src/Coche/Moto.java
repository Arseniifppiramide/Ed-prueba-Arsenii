package Coche;

public class Moto extends Vehiculo{
    double coste;

    protected Moto(String matricula, double coste) {
        super(matricula);
        this.coste = coste;
    }


    @Override
    public double calcularCosteKm() {
        return coste;
    }

    @Override
    public String toString() {
        return "Moto{" +
                "coste=" + coste +
                '}';
    }
}
